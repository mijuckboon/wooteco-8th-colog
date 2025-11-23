package jinwoong.colog.problem.infrastructure.jpa.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jinwoong.colog.problem.infrastructure.jpa.entity.ProblemEntity;
import jinwoong.colog.problem.presentation.dto.request.ProblemSearchRequest;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class JpaProblemRepositoryImpl implements JpaProblemRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<ProblemEntity> searchProblems(ProblemSearchRequest request) {
        StringBuilder sql = new StringBuilder("SELECT * FROM problem p WHERE 1=1");
        Map<String, Object> params = new HashMap<>();

        appendLikeClause(sql, params, "title", request.getTitleContains());
        appendInClause(sql, params, "source", request.getTargetSources());
        appendInClause(sql, params, "difficulty", request.getTargetDifficulties());
        appendJsonContainsClause(sql, params, "algorithm_type", request.getTargetAlgorithmTypes());
        appendJsonContainsClause(sql, params, "category", request.getTargetCategories());
        appendJsonContainsClause(sql, params, "class", request.getTargetClasses());
        appendEqualsClause(sql, params, "status", request.getStatus());

        Query query = entityManager.createNativeQuery(sql.toString(), ProblemEntity.class);
        params.forEach(query::setParameter);

        Integer page = getZeroBasedPage(request.getPage());
        Integer size = request.getSize();
        if (page != null && size != null) {
            query.setFirstResult(page * size); // offset
        }
        if (size != null) {
            query.setMaxResults(size);
        }

        return query.getResultList();
    }

    public long countProblems(ProblemSearchRequest request) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM problem p WHERE 1=1");
        Map<String, Object> params = new HashMap<>();

        appendLikeClause(sql, params, "title", request.getTitleContains());
        appendInClause(sql, params, "source", request.getTargetSources());
        appendInClause(sql, params, "difficulty", request.getTargetDifficulties());
        appendJsonContainsClause(sql, params, "algorithm_type", request.getTargetAlgorithmTypes());
        appendJsonContainsClause(sql, params, "category", request.getTargetCategories());
        appendJsonContainsClause(sql, params, "class", request.getTargetClasses());
        appendEqualsClause(sql, params, "status", request.getStatus());

        Query query = entityManager.createNativeQuery(sql.toString(), Long.class);
        params.forEach(query::setParameter);
        return (long) query.getSingleResult();
    }

    private Integer getZeroBasedPage(Integer page) {
        if (page == null) {
            return null;
        }
        return page - 1;
    }

    private void appendLikeClause(StringBuilder jpql, Map<String, Object> params,
                                  String fieldName, String value) {
        if (StringUtils.hasText(value)) {
            jpql.append(" AND p.").append(fieldName).append(" LIKE :").append(fieldName);
            params.put(fieldName, "%" + value + "%");
        }
    }

    private <T> void appendInClause(StringBuilder jpql, Map<String, Object> params,
                                    String fieldName, List<T> values) {
        if (values == null) {
            return;
        }

        if (values.isEmpty()) {
            jpql.append(" AND 1=0");
            return;
        }

        List<String> stringValues = values.stream()
                .map(Object::toString)
                .toList();

        jpql.append(" AND p.")
                .append(fieldName)
                .append(" IN :")
                .append(fieldName);
        params.put(fieldName, stringValues);
    }

    private <E extends Enum<E>> void appendJsonContainsClause(StringBuilder sql, Map<String,Object> params, String column, List<E> values) {
        if (values == null || values.isEmpty()) return;
        sql.append(" AND (");
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) sql.append(" OR ");
            sql.append("JSON_CONTAINS(").append(column).append(", :").append(column).append(i).append(")");
            params.put(column + i, "\"" + values.get(i).name() + "\"");
        }
        sql.append(")");
    }

    private <T> void appendEqualsClause(StringBuilder jpql, Map<String, Object> params,
                                    String fieldName, T value) {
        if (value != null) {
            jpql.append(" AND p.").append(fieldName).append(" = :").append(fieldName);
            params.put(fieldName, value);
        }
    }
}

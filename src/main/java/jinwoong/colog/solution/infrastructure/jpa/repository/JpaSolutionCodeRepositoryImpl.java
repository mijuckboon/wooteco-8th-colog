package jinwoong.colog.solution.infrastructure.jpa.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jinwoong.colog.solution.infrastructure.jpa.entity.SolutionCodeEntity;
import jinwoong.colog.solution.presentation.dto.request.CodeSearchRequest;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class JpaSolutionCodeRepositoryImpl implements JpaSolutionCodeRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<SolutionCodeEntity> searchCodes(CodeSearchRequest request) {
        StringBuilder jpql = new StringBuilder("SELECT sc FROM SolutionCodeEntity sc WHERE 1=1");
        Map<String, Object> params = new HashMap<>();

        appendLikeClause(jpql, params, "title", request.getTitleContains());
        appendInClause(jpql, params, "language", request.getTargetLanguages());
        appendEqualsClause(jpql, params, "status", request.getStatus());
        appendEqualsClause(jpql, params, "problem.id", request.getProblemId(), "problemId");

        TypedQuery<SolutionCodeEntity> query = entityManager.createQuery(jpql.toString(), SolutionCodeEntity.class);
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

    public long countCodes(CodeSearchRequest request) {
        StringBuilder jpql = new StringBuilder("SELECT COUNT(sc) FROM SolutionCodeEntity sc WHERE 1=1");
        Map<String, Object> params = new HashMap<>();

        appendLikeClause(jpql, params, "title", request.getTitleContains());
        appendInClause(jpql, params, "language", request.getTargetLanguages());
        appendEqualsClause(jpql, params, "status", request.getStatus());
        appendEqualsClause(jpql, params, "problem.id", request.getProblemId(), "problemId");

        TypedQuery<Long> query = entityManager.createQuery(jpql.toString(), Long.class);
        params.forEach(query::setParameter);
        return query.getSingleResult();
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
            jpql.append(" AND sc.").append(fieldName).append(" LIKE :").append(fieldName);
            params.put(fieldName, "%" + value + "%");
        }
    }

    private <T> void appendInClause(StringBuilder jpql, Map<String, Object> params,
                                    String fieldName, List<T> values) {
        if (values == null) return;

        if (values.isEmpty()) {
            jpql.append(" AND 1=0");
            return;
        }

        jpql.append(" AND sc.")
                .append(fieldName)
                .append(" IN :")
                .append(fieldName);
        params.put(fieldName, values);
    }

    private <T> void appendEqualsClause(StringBuilder jpql, Map<String, Object> params,
                                    String fieldName, T value) {
        if (value != null) {
            jpql.append(" AND sc.").append(fieldName).append(" = :").append(fieldName);
            params.put(fieldName, value);
        }
    }

    private <T> void appendEqualsClause(
            StringBuilder jpql,
            Map<String, Object> params,
            String fieldName,
            T value,
            String paramName
    ) {
        if (value != null) {
            jpql.append(" AND ").append(fieldName).append(" = :").append(paramName);
            params.put(paramName, value);
        }
    }
}

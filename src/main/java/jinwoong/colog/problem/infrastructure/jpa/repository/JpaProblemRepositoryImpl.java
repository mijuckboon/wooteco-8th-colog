package jinwoong.colog.problem.infrastructure.jpa.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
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
        StringBuilder jpql = new StringBuilder("SELECT p FROM ProblemEntity p WHERE 1=1");
        Map<String, Object> params = new HashMap<>();

        appendLikeClause(jpql, params, "title", request.getTitleContains());
        appendInClause(jpql, params, "source", request.getTargetSources());
        appendInClause(jpql, params, "difficulty", request.getTargetDifficultys());
        appendInClause(jpql, params, "algorithmType", request.getTargetAlgorithmTypes());
        appendInClause(jpql, params, "category", request.getTargetCategories());
        appendInClause(jpql, params, "problemClass", request.getTargetClasses());
        appendEqualsClause(jpql, params, "status", request.getStatus());

        TypedQuery<ProblemEntity> query = entityManager.createQuery(jpql.toString(), ProblemEntity.class);
        params.forEach(query::setParameter);
        return query.getResultList();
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
        if (values == null) return;

        if (values.isEmpty()) {
            jpql.append(" AND 1=0");
            return;
        }

        jpql.append(" AND p.")
                .append(fieldName)
                .append(" IN :")
                .append(fieldName);
        params.put(fieldName, values);
    }

    private <T> void appendEqualsClause(StringBuilder jpql, Map<String, Object> params,
                                    String fieldName, T value) {
        if (value != null) {
            jpql.append(" AND p.").append(fieldName).append(" = :").append(fieldName);
            params.put(fieldName, value);
        }
    }
}

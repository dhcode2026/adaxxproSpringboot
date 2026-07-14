package com.adz.adzimpression.service.creatives;

import com.adz.adzimpression.model.Creatives;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CreativesSpecification {


    public static Specification<Creatives> filterCreatives(String status, String type,Long brandId, LocalDateTime startDate, LocalDateTime endDate) {

        return (root,query,criteriaBuilder) ->
        {

            List<Predicate> predicates = new ArrayList<>();


            if (status != null) {
                predicates.add(criteriaBuilder.equal(
                        criteriaBuilder.lower(root.get("status")),
                        status.toLowerCase()
                ));
            }

            if (type != null) {
                predicates.add(criteriaBuilder.equal(
                        criteriaBuilder.lower(root.get("type")),
                        type.toLowerCase()
                ));
            }

            if (brandId != null) {
                Join<Object, Object> brandJoin = root.join("brands", JoinType.LEFT);
                predicates.add(criteriaBuilder.equal(brandJoin.get("brandId"), brandId));
            }

            if (startDate != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"), startDate));
            }

            if (endDate != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("createdAt"), endDate));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));

        };
    }
}

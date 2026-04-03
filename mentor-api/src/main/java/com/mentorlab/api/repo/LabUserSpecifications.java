package com.mentorlab.api.repo;

import com.mentorlab.api.domain.LabUser;
import org.springframework.data.jpa.domain.Specification;

public final class LabUserSpecifications {

    private LabUserSpecifications() {}

    public static Specification<LabUser> roleIs(String role) {
        return (root, q, cb) -> role == null || role.isBlank()
                ? cb.conjunction()
                : cb.equal(cb.upper(root.get("role")), role.toUpperCase());
    }

    public static Specification<LabUser> specialtyContains(String fragment) {
        return (root, q, cb) -> fragment == null || fragment.isBlank()
                ? cb.conjunction()
                : cb.like(cb.lower(root.get("specialty")), "%" + fragment.toLowerCase() + "%");
    }
}

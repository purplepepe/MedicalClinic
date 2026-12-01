package com.maksles.medicalclinic.repository;

import com.maksles.medicalclinic.dto.SearchPatientCommand;
import com.maksles.medicalclinic.model.Patient;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public final class PatientSpecification {

    //dynamiczne zapytanie (Criteria API) - dokładamy tylko te warunki, które przeszły w URL
    private PatientSpecification() {
    }

    public static Specification<Patient> matches(SearchPatientCommand command) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            addContains(predicates, root, cb, "email", command.email());
            addContains(predicates, root, cb, "idCardNo", command.idCardNo());
            addContains(predicates, root, cb, "firstName", command.firstName());
            addContains(predicates, root, cb, "lastName", command.lastName());
            addContains(predicates, root, cb, "phoneNumber", command.phoneNumber());
            if (command.birthday() != null) {
                predicates.add(cb.equal(root.get("birthday"), command.birthday()));
            }
            //brak filtrów = and() bez warunków = wszyscy pacjenci
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    // LIKE %wartość% bez względu na wielkość liter, puste parametry pomijamy
    private static void addContains(List<Predicate> predicates, Root<Patient> root, CriteriaBuilder cb,
                                    String field, String value) {
        if (value == null || value.isBlank()) {
            return;
        }
        predicates.add(cb.like(cb.lower(root.get(field)), "%" + value.toLowerCase() + "%"));
    }
}

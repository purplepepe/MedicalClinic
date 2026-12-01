package com.maksles.medicalclinic.repository;

import com.maksles.medicalclinic.model.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;


public interface PatientRepository extends JpaRepository<Patient, Long>, JpaSpecificationExecutor<Patient> {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByUserId(Long userId);

    @Override
    @EntityGraph(attributePaths = "user")
    Optional<Patient> findById(Long id);

    @Override
    @EntityGraph(attributePaths = "user")
    Page<Patient> findAll(Pageable pageable);

    @Override
    @EntityGraph(attributePaths = "user")
    Page<Patient> findAll(Specification<Patient> spec, Pageable pageable);
}

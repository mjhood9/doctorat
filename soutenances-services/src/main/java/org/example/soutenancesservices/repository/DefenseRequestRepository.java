package org.example.soutenancesservices.repository;


import org.example.soutenancesservices.enums.DefenseStatus;
import org.example.soutenancesservices.model.DefenseRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface DefenseRequestRepository extends JpaRepository<DefenseRequest, Long> {


    Optional<DefenseRequest> findByUserId(Long userId);


    Optional<DefenseRequest> findByUserIdAndStatusNot(Long userId, DefenseStatus status);
}
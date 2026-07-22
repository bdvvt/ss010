package com.example.ss010.models.repositories;

import com.example.ss010.models.dto.res.DoctorRes;
import com.example.ss010.models.entities.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface IDoctorRepository extends JpaRepository<Doctor,Long> {
    @Query("""
                    SELECT new com.example.ss010.models.dto.res.DoctorRes(d.id,d.fullName,d.specialty,d.phoneNumber,d.email,d.experienceYears,d.avatarUrl)
                    FROM Doctor d
                    WHERE d.fullName LIKE concat('%',:search,'%')
                    """)
    Page<DoctorRes> findAllBySearch(@Param("search") String search, Pageable pageable);
}

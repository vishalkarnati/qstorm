package com.example.queuingmechanism.repository;

import com.example.queuingmechanism.entity.ApplicationForm;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationFormRepository extends JpaRepository<ApplicationForm, Long> {
    boolean existsByPhone(String phone);

}

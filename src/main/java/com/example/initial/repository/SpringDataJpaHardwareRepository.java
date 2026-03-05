package com.example.initial.repository;

import com.example.initial.domain.Hardware;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Primary
@Repository
public interface SpringDataJpaHardwareRepository extends JpaRepository<Hardware,Integer> {

    List<Hardware> findByCode(String code);
}

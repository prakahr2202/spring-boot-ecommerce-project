package com.infosys.spring_boot_ecommerce_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infosys.spring_boot_ecommerce_project.entity.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Integer>{
   public Admin  findByEmail(String email);
}

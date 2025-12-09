package com.MicroService.JobApplication.Company.Repository;

import com.MicroService.JobApplication.Company.Model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyRepository extends JpaRepository<Company,Long> {
}

package com.MicroService.JobApplication.Company.Service;

import com.MicroService.JobApplication.Company.Model.Company;

import java.util.List;

public interface CompanyServiceInterface {
    List<Company> getAlCompanies();
    boolean updateCompany(Long id ,Company company);
    void createCompany(Company company);
    boolean deleteCompanyById(Long id);
    Company getCompanyById(Long id);
}

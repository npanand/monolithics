package com.MicroService.JobApplication.Company.Controller;

import com.MicroService.JobApplication.Company.Model.Company;
import com.MicroService.JobApplication.Company.Service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/Company")
public class CompanyController {

    private CompanyService companyService;
    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }
    @GetMapping("/")
    public ResponseEntity<List<Company>> getAllCompanies(){
       List<Company> totalCompany = companyService.getAlCompanies();
       if(totalCompany.size()>0){
           return new ResponseEntity<>(totalCompany, HttpStatus.OK);
       }
       return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateCompany(@PathVariable Long id, @RequestBody Company company){
        boolean isupdated = companyService.updateCompany(id,company);
        if(isupdated){
            return  new ResponseEntity<>("Company Updated",HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/")
    public ResponseEntity<String> addCompany(@Valid  @RequestBody Company company){
        companyService.createCompany(company);
        return new ResponseEntity<>("Company updated Successfully",HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCompany(@PathVariable Long id){
        boolean companyDeleted = companyService.deleteCompanyById(id);
        if(companyDeleted){
            return new ResponseEntity<>("SuccessFully company Delete",HttpStatus.OK);
        }
        return new ResponseEntity<>("Company Not Found",HttpStatus.NOT_FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(@PathVariable Long id){
        Company company = companyService.getCompanyById(id);
        if(company!=null){
            return new ResponseEntity<>(company,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}

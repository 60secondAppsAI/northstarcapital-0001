package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.CompanyPerformance;
import com.northstarcapital.dto.CompanyPerformanceDTO;
import com.northstarcapital.dto.CompanyPerformanceSearchDTO;
import com.northstarcapital.dto.CompanyPerformancePageDTO;
import com.northstarcapital.dto.CompanyPerformanceConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CompanyPerformanceService extends GenericService<CompanyPerformance, Integer> {

	List<CompanyPerformance> findAll();

	ResultDTO addCompanyPerformance(CompanyPerformanceDTO companyPerformanceDTO, RequestDTO requestDTO);

	ResultDTO updateCompanyPerformance(CompanyPerformanceDTO companyPerformanceDTO, RequestDTO requestDTO);

    Page<CompanyPerformance> getAllCompanyPerformances(Pageable pageable);

    Page<CompanyPerformance> getAllCompanyPerformances(Specification<CompanyPerformance> spec, Pageable pageable);

	ResponseEntity<CompanyPerformancePageDTO> getCompanyPerformances(CompanyPerformanceSearchDTO companyPerformanceSearchDTO);
	
	List<CompanyPerformanceDTO> convertCompanyPerformancesToCompanyPerformanceDTOs(List<CompanyPerformance> companyPerformances, CompanyPerformanceConvertCriteriaDTO convertCriteria);

	CompanyPerformanceDTO getCompanyPerformanceDTOById(Integer companyPerformanceId);







}






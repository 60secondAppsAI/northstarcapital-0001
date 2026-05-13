package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.PortfolioCompany;
import com.northstarcapital.dto.PortfolioCompanyDTO;
import com.northstarcapital.dto.PortfolioCompanySearchDTO;
import com.northstarcapital.dto.PortfolioCompanyPageDTO;
import com.northstarcapital.dto.PortfolioCompanyConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PortfolioCompanyService extends GenericService<PortfolioCompany, Integer> {

	List<PortfolioCompany> findAll();

	ResultDTO addPortfolioCompany(PortfolioCompanyDTO portfolioCompanyDTO, RequestDTO requestDTO);

	ResultDTO updatePortfolioCompany(PortfolioCompanyDTO portfolioCompanyDTO, RequestDTO requestDTO);

    Page<PortfolioCompany> getAllPortfolioCompanys(Pageable pageable);

    Page<PortfolioCompany> getAllPortfolioCompanys(Specification<PortfolioCompany> spec, Pageable pageable);

	ResponseEntity<PortfolioCompanyPageDTO> getPortfolioCompanys(PortfolioCompanySearchDTO portfolioCompanySearchDTO);
	
	List<PortfolioCompanyDTO> convertPortfolioCompanysToPortfolioCompanyDTOs(List<PortfolioCompany> portfolioCompanys, PortfolioCompanyConvertCriteriaDTO convertCriteria);

	PortfolioCompanyDTO getPortfolioCompanyDTOById(Integer portfolioCompanyId);







}






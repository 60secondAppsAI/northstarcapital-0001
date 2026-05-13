package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.Investment;
import com.northstarcapital.dto.InvestmentDTO;
import com.northstarcapital.dto.InvestmentSearchDTO;
import com.northstarcapital.dto.InvestmentPageDTO;
import com.northstarcapital.dto.InvestmentConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface InvestmentService extends GenericService<Investment, Integer> {

	List<Investment> findAll();

	ResultDTO addInvestment(InvestmentDTO investmentDTO, RequestDTO requestDTO);

	ResultDTO updateInvestment(InvestmentDTO investmentDTO, RequestDTO requestDTO);

    Page<Investment> getAllInvestments(Pageable pageable);

    Page<Investment> getAllInvestments(Specification<Investment> spec, Pageable pageable);

	ResponseEntity<InvestmentPageDTO> getInvestments(InvestmentSearchDTO investmentSearchDTO);
	
	List<InvestmentDTO> convertInvestmentsToInvestmentDTOs(List<Investment> investments, InvestmentConvertCriteriaDTO convertCriteria);

	InvestmentDTO getInvestmentDTOById(Integer investmentId);







}






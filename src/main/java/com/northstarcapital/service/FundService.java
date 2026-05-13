package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.Fund;
import com.northstarcapital.dto.FundDTO;
import com.northstarcapital.dto.FundSearchDTO;
import com.northstarcapital.dto.FundPageDTO;
import com.northstarcapital.dto.FundConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface FundService extends GenericService<Fund, Integer> {

	List<Fund> findAll();

	ResultDTO addFund(FundDTO fundDTO, RequestDTO requestDTO);

	ResultDTO updateFund(FundDTO fundDTO, RequestDTO requestDTO);

    Page<Fund> getAllFunds(Pageable pageable);

    Page<Fund> getAllFunds(Specification<Fund> spec, Pageable pageable);

	ResponseEntity<FundPageDTO> getFunds(FundSearchDTO fundSearchDTO);
	
	List<FundDTO> convertFundsToFundDTOs(List<Fund> funds, FundConvertCriteriaDTO convertCriteria);

	FundDTO getFundDTOById(Integer fundId);







}






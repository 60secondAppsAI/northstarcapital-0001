package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.FundManager;
import com.northstarcapital.dto.FundManagerDTO;
import com.northstarcapital.dto.FundManagerSearchDTO;
import com.northstarcapital.dto.FundManagerPageDTO;
import com.northstarcapital.dto.FundManagerConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface FundManagerService extends GenericService<FundManager, Integer> {

	List<FundManager> findAll();

	ResultDTO addFundManager(FundManagerDTO fundManagerDTO, RequestDTO requestDTO);

	ResultDTO updateFundManager(FundManagerDTO fundManagerDTO, RequestDTO requestDTO);

    Page<FundManager> getAllFundManagers(Pageable pageable);

    Page<FundManager> getAllFundManagers(Specification<FundManager> spec, Pageable pageable);

	ResponseEntity<FundManagerPageDTO> getFundManagers(FundManagerSearchDTO fundManagerSearchDTO);
	
	List<FundManagerDTO> convertFundManagersToFundManagerDTOs(List<FundManager> fundManagers, FundManagerConvertCriteriaDTO convertCriteria);

	FundManagerDTO getFundManagerDTOById(Integer fundManagerId);







}






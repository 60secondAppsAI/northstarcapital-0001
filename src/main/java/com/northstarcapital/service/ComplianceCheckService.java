package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.ComplianceCheck;
import com.northstarcapital.dto.ComplianceCheckDTO;
import com.northstarcapital.dto.ComplianceCheckSearchDTO;
import com.northstarcapital.dto.ComplianceCheckPageDTO;
import com.northstarcapital.dto.ComplianceCheckConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ComplianceCheckService extends GenericService<ComplianceCheck, Integer> {

	List<ComplianceCheck> findAll();

	ResultDTO addComplianceCheck(ComplianceCheckDTO complianceCheckDTO, RequestDTO requestDTO);

	ResultDTO updateComplianceCheck(ComplianceCheckDTO complianceCheckDTO, RequestDTO requestDTO);

    Page<ComplianceCheck> getAllComplianceChecks(Pageable pageable);

    Page<ComplianceCheck> getAllComplianceChecks(Specification<ComplianceCheck> spec, Pageable pageable);

	ResponseEntity<ComplianceCheckPageDTO> getComplianceChecks(ComplianceCheckSearchDTO complianceCheckSearchDTO);
	
	List<ComplianceCheckDTO> convertComplianceChecksToComplianceCheckDTOs(List<ComplianceCheck> complianceChecks, ComplianceCheckConvertCriteriaDTO convertCriteria);

	ComplianceCheckDTO getComplianceCheckDTOById(Integer complianceCheckId);







}






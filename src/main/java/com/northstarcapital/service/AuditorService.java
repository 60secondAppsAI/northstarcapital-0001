package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.Auditor;
import com.northstarcapital.dto.AuditorDTO;
import com.northstarcapital.dto.AuditorSearchDTO;
import com.northstarcapital.dto.AuditorPageDTO;
import com.northstarcapital.dto.AuditorConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AuditorService extends GenericService<Auditor, Integer> {

	List<Auditor> findAll();

	ResultDTO addAuditor(AuditorDTO auditorDTO, RequestDTO requestDTO);

	ResultDTO updateAuditor(AuditorDTO auditorDTO, RequestDTO requestDTO);

    Page<Auditor> getAllAuditors(Pageable pageable);

    Page<Auditor> getAllAuditors(Specification<Auditor> spec, Pageable pageable);

	ResponseEntity<AuditorPageDTO> getAuditors(AuditorSearchDTO auditorSearchDTO);
	
	List<AuditorDTO> convertAuditorsToAuditorDTOs(List<Auditor> auditors, AuditorConvertCriteriaDTO convertCriteria);

	AuditorDTO getAuditorDTOById(Integer auditorId);







}






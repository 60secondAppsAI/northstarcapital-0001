package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.DueDiligence;
import com.northstarcapital.dto.DueDiligenceDTO;
import com.northstarcapital.dto.DueDiligenceSearchDTO;
import com.northstarcapital.dto.DueDiligencePageDTO;
import com.northstarcapital.dto.DueDiligenceConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface DueDiligenceService extends GenericService<DueDiligence, Integer> {

	List<DueDiligence> findAll();

	ResultDTO addDueDiligence(DueDiligenceDTO dueDiligenceDTO, RequestDTO requestDTO);

	ResultDTO updateDueDiligence(DueDiligenceDTO dueDiligenceDTO, RequestDTO requestDTO);

    Page<DueDiligence> getAllDueDiligences(Pageable pageable);

    Page<DueDiligence> getAllDueDiligences(Specification<DueDiligence> spec, Pageable pageable);

	ResponseEntity<DueDiligencePageDTO> getDueDiligences(DueDiligenceSearchDTO dueDiligenceSearchDTO);
	
	List<DueDiligenceDTO> convertDueDiligencesToDueDiligenceDTOs(List<DueDiligence> dueDiligences, DueDiligenceConvertCriteriaDTO convertCriteria);

	DueDiligenceDTO getDueDiligenceDTOById(Integer dueDiligenceId);







}






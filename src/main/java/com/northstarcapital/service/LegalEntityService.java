package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.LegalEntity;
import com.northstarcapital.dto.LegalEntityDTO;
import com.northstarcapital.dto.LegalEntitySearchDTO;
import com.northstarcapital.dto.LegalEntityPageDTO;
import com.northstarcapital.dto.LegalEntityConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface LegalEntityService extends GenericService<LegalEntity, Integer> {

	List<LegalEntity> findAll();

	ResultDTO addLegalEntity(LegalEntityDTO legalEntityDTO, RequestDTO requestDTO);

	ResultDTO updateLegalEntity(LegalEntityDTO legalEntityDTO, RequestDTO requestDTO);

    Page<LegalEntity> getAllLegalEntitys(Pageable pageable);

    Page<LegalEntity> getAllLegalEntitys(Specification<LegalEntity> spec, Pageable pageable);

	ResponseEntity<LegalEntityPageDTO> getLegalEntitys(LegalEntitySearchDTO legalEntitySearchDTO);
	
	List<LegalEntityDTO> convertLegalEntitysToLegalEntityDTOs(List<LegalEntity> legalEntitys, LegalEntityConvertCriteriaDTO convertCriteria);

	LegalEntityDTO getLegalEntityDTOById(Integer legalEntityId);







}






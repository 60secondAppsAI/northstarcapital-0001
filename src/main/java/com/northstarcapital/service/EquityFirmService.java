package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.EquityFirm;
import com.northstarcapital.dto.EquityFirmDTO;
import com.northstarcapital.dto.EquityFirmSearchDTO;
import com.northstarcapital.dto.EquityFirmPageDTO;
import com.northstarcapital.dto.EquityFirmConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface EquityFirmService extends GenericService<EquityFirm, Integer> {

	List<EquityFirm> findAll();

	ResultDTO addEquityFirm(EquityFirmDTO equityFirmDTO, RequestDTO requestDTO);

	ResultDTO updateEquityFirm(EquityFirmDTO equityFirmDTO, RequestDTO requestDTO);

    Page<EquityFirm> getAllEquityFirms(Pageable pageable);

    Page<EquityFirm> getAllEquityFirms(Specification<EquityFirm> spec, Pageable pageable);

	ResponseEntity<EquityFirmPageDTO> getEquityFirms(EquityFirmSearchDTO equityFirmSearchDTO);
	
	List<EquityFirmDTO> convertEquityFirmsToEquityFirmDTOs(List<EquityFirm> equityFirms, EquityFirmConvertCriteriaDTO convertCriteria);

	EquityFirmDTO getEquityFirmDTOById(Integer equityFirmId);







}






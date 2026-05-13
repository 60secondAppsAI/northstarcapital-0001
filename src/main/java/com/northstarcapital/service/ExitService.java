package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.Exit;
import com.northstarcapital.dto.ExitDTO;
import com.northstarcapital.dto.ExitSearchDTO;
import com.northstarcapital.dto.ExitPageDTO;
import com.northstarcapital.dto.ExitConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ExitService extends GenericService<Exit, Integer> {

	List<Exit> findAll();

	ResultDTO addExit(ExitDTO exitDTO, RequestDTO requestDTO);

	ResultDTO updateExit(ExitDTO exitDTO, RequestDTO requestDTO);

    Page<Exit> getAllExits(Pageable pageable);

    Page<Exit> getAllExits(Specification<Exit> spec, Pageable pageable);

	ResponseEntity<ExitPageDTO> getExits(ExitSearchDTO exitSearchDTO);
	
	List<ExitDTO> convertExitsToExitDTOs(List<Exit> exits, ExitConvertCriteriaDTO convertCriteria);

	ExitDTO getExitDTOById(Integer exitId);







}






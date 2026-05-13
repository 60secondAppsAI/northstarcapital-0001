package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.AdvisoryBoard;
import com.northstarcapital.dto.AdvisoryBoardDTO;
import com.northstarcapital.dto.AdvisoryBoardSearchDTO;
import com.northstarcapital.dto.AdvisoryBoardPageDTO;
import com.northstarcapital.dto.AdvisoryBoardConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AdvisoryBoardService extends GenericService<AdvisoryBoard, Integer> {

	List<AdvisoryBoard> findAll();

	ResultDTO addAdvisoryBoard(AdvisoryBoardDTO advisoryBoardDTO, RequestDTO requestDTO);

	ResultDTO updateAdvisoryBoard(AdvisoryBoardDTO advisoryBoardDTO, RequestDTO requestDTO);

    Page<AdvisoryBoard> getAllAdvisoryBoards(Pageable pageable);

    Page<AdvisoryBoard> getAllAdvisoryBoards(Specification<AdvisoryBoard> spec, Pageable pageable);

	ResponseEntity<AdvisoryBoardPageDTO> getAdvisoryBoards(AdvisoryBoardSearchDTO advisoryBoardSearchDTO);
	
	List<AdvisoryBoardDTO> convertAdvisoryBoardsToAdvisoryBoardDTOs(List<AdvisoryBoard> advisoryBoards, AdvisoryBoardConvertCriteriaDTO convertCriteria);

	AdvisoryBoardDTO getAdvisoryBoardDTOById(Integer advisoryBoardId);







}






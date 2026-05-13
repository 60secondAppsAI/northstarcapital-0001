package com.northstarcapital.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.service.impl.GenericServiceImpl;
import com.northstarcapital.dao.AdvisoryBoardDAO;
import com.northstarcapital.domain.AdvisoryBoard;
import com.northstarcapital.dto.AdvisoryBoardDTO;
import com.northstarcapital.dto.AdvisoryBoardSearchDTO;
import com.northstarcapital.dto.AdvisoryBoardPageDTO;
import com.northstarcapital.dto.AdvisoryBoardConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.AdvisoryBoardService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class AdvisoryBoardServiceImpl extends GenericServiceImpl<AdvisoryBoard, Integer> implements AdvisoryBoardService {

    private final static Logger logger = LoggerFactory.getLogger(AdvisoryBoardServiceImpl.class);

	@Autowired
	AdvisoryBoardDAO advisoryBoardDao;

	


	@Override
	public GenericDAO<AdvisoryBoard, Integer> getDAO() {
		return (GenericDAO<AdvisoryBoard, Integer>) advisoryBoardDao;
	}
	
	public List<AdvisoryBoard> findAll () {
		List<AdvisoryBoard> advisoryBoards = advisoryBoardDao.findAll();
		
		return advisoryBoards;	
		
	}

	public ResultDTO addAdvisoryBoard(AdvisoryBoardDTO advisoryBoardDTO, RequestDTO requestDTO) {

		AdvisoryBoard advisoryBoard = new AdvisoryBoard();

		advisoryBoard.setAdvisoryBoardId(advisoryBoardDTO.getAdvisoryBoardId());


		advisoryBoard.setName(advisoryBoardDTO.getName());


		advisoryBoard.setEstablishedDate(advisoryBoardDTO.getEstablishedDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		advisoryBoard = advisoryBoardDao.save(advisoryBoard);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<AdvisoryBoard> getAllAdvisoryBoards(Pageable pageable) {
		return advisoryBoardDao.findAll(pageable);
	}

	public Page<AdvisoryBoard> getAllAdvisoryBoards(Specification<AdvisoryBoard> spec, Pageable pageable) {
		return advisoryBoardDao.findAll(spec, pageable);
	}

	public ResponseEntity<AdvisoryBoardPageDTO> getAdvisoryBoards(AdvisoryBoardSearchDTO advisoryBoardSearchDTO) {
	
			Integer advisoryBoardId = advisoryBoardSearchDTO.getAdvisoryBoardId(); 
 			String name = advisoryBoardSearchDTO.getName(); 
   			String sortBy = advisoryBoardSearchDTO.getSortBy();
			String sortOrder = advisoryBoardSearchDTO.getSortOrder();
			String searchQuery = advisoryBoardSearchDTO.getSearchQuery();
			Integer page = advisoryBoardSearchDTO.getPage();
			Integer size = advisoryBoardSearchDTO.getSize();

	        Specification<AdvisoryBoard> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, advisoryBoardId, "advisoryBoardId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<AdvisoryBoard> advisoryBoards = this.getAllAdvisoryBoards(spec, pageable);
		
		//System.out.println(String.valueOf(advisoryBoards.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(advisoryBoards.getTotalPages()));
		
		List<AdvisoryBoard> advisoryBoardsList = advisoryBoards.getContent();
		
		AdvisoryBoardConvertCriteriaDTO convertCriteria = new AdvisoryBoardConvertCriteriaDTO();
		List<AdvisoryBoardDTO> advisoryBoardDTOs = this.convertAdvisoryBoardsToAdvisoryBoardDTOs(advisoryBoardsList,convertCriteria);
		
		AdvisoryBoardPageDTO advisoryBoardPageDTO = new AdvisoryBoardPageDTO();
		advisoryBoardPageDTO.setAdvisoryBoards(advisoryBoardDTOs);
		advisoryBoardPageDTO.setTotalElements(advisoryBoards.getTotalElements());
		return ResponseEntity.ok(advisoryBoardPageDTO);
	}

	public List<AdvisoryBoardDTO> convertAdvisoryBoardsToAdvisoryBoardDTOs(List<AdvisoryBoard> advisoryBoards, AdvisoryBoardConvertCriteriaDTO convertCriteria) {
		
		List<AdvisoryBoardDTO> advisoryBoardDTOs = new ArrayList<AdvisoryBoardDTO>();
		
		for (AdvisoryBoard advisoryBoard : advisoryBoards) {
			advisoryBoardDTOs.add(convertAdvisoryBoardToAdvisoryBoardDTO(advisoryBoard,convertCriteria));
		}
		
		return advisoryBoardDTOs;

	}
	
	public AdvisoryBoardDTO convertAdvisoryBoardToAdvisoryBoardDTO(AdvisoryBoard advisoryBoard, AdvisoryBoardConvertCriteriaDTO convertCriteria) {
		
		AdvisoryBoardDTO advisoryBoardDTO = new AdvisoryBoardDTO();
		
		advisoryBoardDTO.setAdvisoryBoardId(advisoryBoard.getAdvisoryBoardId());

	
		advisoryBoardDTO.setName(advisoryBoard.getName());

	
		advisoryBoardDTO.setEstablishedDate(advisoryBoard.getEstablishedDate());

	

		
		return advisoryBoardDTO;
	}

	public ResultDTO updateAdvisoryBoard(AdvisoryBoardDTO advisoryBoardDTO, RequestDTO requestDTO) {
		
		AdvisoryBoard advisoryBoard = advisoryBoardDao.getById(advisoryBoardDTO.getAdvisoryBoardId());

		advisoryBoard.setAdvisoryBoardId(ControllerUtils.setValue(advisoryBoard.getAdvisoryBoardId(), advisoryBoardDTO.getAdvisoryBoardId()));

		advisoryBoard.setName(ControllerUtils.setValue(advisoryBoard.getName(), advisoryBoardDTO.getName()));

		advisoryBoard.setEstablishedDate(ControllerUtils.setValue(advisoryBoard.getEstablishedDate(), advisoryBoardDTO.getEstablishedDate()));



        advisoryBoard = advisoryBoardDao.save(advisoryBoard);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AdvisoryBoardDTO getAdvisoryBoardDTOById(Integer advisoryBoardId) {
	
		AdvisoryBoard advisoryBoard = advisoryBoardDao.getById(advisoryBoardId);
			
		
		AdvisoryBoardConvertCriteriaDTO convertCriteria = new AdvisoryBoardConvertCriteriaDTO();
		return(this.convertAdvisoryBoardToAdvisoryBoardDTO(advisoryBoard,convertCriteria));
	}







}

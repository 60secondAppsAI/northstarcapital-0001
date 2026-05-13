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
import com.northstarcapital.dao.ExitDAO;
import com.northstarcapital.domain.Exit;
import com.northstarcapital.dto.ExitDTO;
import com.northstarcapital.dto.ExitSearchDTO;
import com.northstarcapital.dto.ExitPageDTO;
import com.northstarcapital.dto.ExitConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.ExitService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class ExitServiceImpl extends GenericServiceImpl<Exit, Integer> implements ExitService {

    private final static Logger logger = LoggerFactory.getLogger(ExitServiceImpl.class);

	@Autowired
	ExitDAO exitDao;

	


	@Override
	public GenericDAO<Exit, Integer> getDAO() {
		return (GenericDAO<Exit, Integer>) exitDao;
	}
	
	public List<Exit> findAll () {
		List<Exit> exits = exitDao.findAll();
		
		return exits;	
		
	}

	public ResultDTO addExit(ExitDTO exitDTO, RequestDTO requestDTO) {

		Exit exit = new Exit();

		exit.setExitId(exitDTO.getExitId());


		exit.setExitDate(exitDTO.getExitDate());


		exit.setReturnOnInvestment(exitDTO.getReturnOnInvestment());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		exit = exitDao.save(exit);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Exit> getAllExits(Pageable pageable) {
		return exitDao.findAll(pageable);
	}

	public Page<Exit> getAllExits(Specification<Exit> spec, Pageable pageable) {
		return exitDao.findAll(spec, pageable);
	}

	public ResponseEntity<ExitPageDTO> getExits(ExitSearchDTO exitSearchDTO) {
	
			Integer exitId = exitSearchDTO.getExitId(); 
    			String sortBy = exitSearchDTO.getSortBy();
			String sortOrder = exitSearchDTO.getSortOrder();
			String searchQuery = exitSearchDTO.getSearchQuery();
			Integer page = exitSearchDTO.getPage();
			Integer size = exitSearchDTO.getSize();

	        Specification<Exit> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, exitId, "exitId"); 
			
 			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<Exit> exits = this.getAllExits(spec, pageable);
		
		//System.out.println(String.valueOf(exits.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(exits.getTotalPages()));
		
		List<Exit> exitsList = exits.getContent();
		
		ExitConvertCriteriaDTO convertCriteria = new ExitConvertCriteriaDTO();
		List<ExitDTO> exitDTOs = this.convertExitsToExitDTOs(exitsList,convertCriteria);
		
		ExitPageDTO exitPageDTO = new ExitPageDTO();
		exitPageDTO.setExits(exitDTOs);
		exitPageDTO.setTotalElements(exits.getTotalElements());
		return ResponseEntity.ok(exitPageDTO);
	}

	public List<ExitDTO> convertExitsToExitDTOs(List<Exit> exits, ExitConvertCriteriaDTO convertCriteria) {
		
		List<ExitDTO> exitDTOs = new ArrayList<ExitDTO>();
		
		for (Exit exit : exits) {
			exitDTOs.add(convertExitToExitDTO(exit,convertCriteria));
		}
		
		return exitDTOs;

	}
	
	public ExitDTO convertExitToExitDTO(Exit exit, ExitConvertCriteriaDTO convertCriteria) {
		
		ExitDTO exitDTO = new ExitDTO();
		
		exitDTO.setExitId(exit.getExitId());

	
		exitDTO.setExitDate(exit.getExitDate());

	
		exitDTO.setReturnOnInvestment(exit.getReturnOnInvestment());

	

		
		return exitDTO;
	}

	public ResultDTO updateExit(ExitDTO exitDTO, RequestDTO requestDTO) {
		
		Exit exit = exitDao.getById(exitDTO.getExitId());

		exit.setExitId(ControllerUtils.setValue(exit.getExitId(), exitDTO.getExitId()));

		exit.setExitDate(ControllerUtils.setValue(exit.getExitDate(), exitDTO.getExitDate()));

		exit.setReturnOnInvestment(ControllerUtils.setValue(exit.getReturnOnInvestment(), exitDTO.getReturnOnInvestment()));



        exit = exitDao.save(exit);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ExitDTO getExitDTOById(Integer exitId) {
	
		Exit exit = exitDao.getById(exitId);
			
		
		ExitConvertCriteriaDTO convertCriteria = new ExitConvertCriteriaDTO();
		return(this.convertExitToExitDTO(exit,convertCriteria));
	}







}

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
import com.northstarcapital.dao.EquityFirmDAO;
import com.northstarcapital.domain.EquityFirm;
import com.northstarcapital.dto.EquityFirmDTO;
import com.northstarcapital.dto.EquityFirmSearchDTO;
import com.northstarcapital.dto.EquityFirmPageDTO;
import com.northstarcapital.dto.EquityFirmConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.EquityFirmService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class EquityFirmServiceImpl extends GenericServiceImpl<EquityFirm, Integer> implements EquityFirmService {

    private final static Logger logger = LoggerFactory.getLogger(EquityFirmServiceImpl.class);

	@Autowired
	EquityFirmDAO equityFirmDao;

	


	@Override
	public GenericDAO<EquityFirm, Integer> getDAO() {
		return (GenericDAO<EquityFirm, Integer>) equityFirmDao;
	}
	
	public List<EquityFirm> findAll () {
		List<EquityFirm> equityFirms = equityFirmDao.findAll();
		
		return equityFirms;	
		
	}

	public ResultDTO addEquityFirm(EquityFirmDTO equityFirmDTO, RequestDTO requestDTO) {

		EquityFirm equityFirm = new EquityFirm();

		equityFirm.setEquityFirmId(equityFirmDTO.getEquityFirmId());


		equityFirm.setName(equityFirmDTO.getName());


		equityFirm.setFoundingDate(equityFirmDTO.getFoundingDate());


		equityFirm.setHeadquarters(equityFirmDTO.getHeadquarters());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		equityFirm = equityFirmDao.save(equityFirm);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<EquityFirm> getAllEquityFirms(Pageable pageable) {
		return equityFirmDao.findAll(pageable);
	}

	public Page<EquityFirm> getAllEquityFirms(Specification<EquityFirm> spec, Pageable pageable) {
		return equityFirmDao.findAll(spec, pageable);
	}

	public ResponseEntity<EquityFirmPageDTO> getEquityFirms(EquityFirmSearchDTO equityFirmSearchDTO) {
	
			Integer equityFirmId = equityFirmSearchDTO.getEquityFirmId(); 
 			String name = equityFirmSearchDTO.getName(); 
   			String headquarters = equityFirmSearchDTO.getHeadquarters(); 
 			String sortBy = equityFirmSearchDTO.getSortBy();
			String sortOrder = equityFirmSearchDTO.getSortOrder();
			String searchQuery = equityFirmSearchDTO.getSearchQuery();
			Integer page = equityFirmSearchDTO.getPage();
			Integer size = equityFirmSearchDTO.getSize();

	        Specification<EquityFirm> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, equityFirmId, "equityFirmId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
 			
			spec = ControllerUtils.andIfNecessary(spec, headquarters, "headquarters"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("headquarters")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<EquityFirm> equityFirms = this.getAllEquityFirms(spec, pageable);
		
		//System.out.println(String.valueOf(equityFirms.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(equityFirms.getTotalPages()));
		
		List<EquityFirm> equityFirmsList = equityFirms.getContent();
		
		EquityFirmConvertCriteriaDTO convertCriteria = new EquityFirmConvertCriteriaDTO();
		List<EquityFirmDTO> equityFirmDTOs = this.convertEquityFirmsToEquityFirmDTOs(equityFirmsList,convertCriteria);
		
		EquityFirmPageDTO equityFirmPageDTO = new EquityFirmPageDTO();
		equityFirmPageDTO.setEquityFirms(equityFirmDTOs);
		equityFirmPageDTO.setTotalElements(equityFirms.getTotalElements());
		return ResponseEntity.ok(equityFirmPageDTO);
	}

	public List<EquityFirmDTO> convertEquityFirmsToEquityFirmDTOs(List<EquityFirm> equityFirms, EquityFirmConvertCriteriaDTO convertCriteria) {
		
		List<EquityFirmDTO> equityFirmDTOs = new ArrayList<EquityFirmDTO>();
		
		for (EquityFirm equityFirm : equityFirms) {
			equityFirmDTOs.add(convertEquityFirmToEquityFirmDTO(equityFirm,convertCriteria));
		}
		
		return equityFirmDTOs;

	}
	
	public EquityFirmDTO convertEquityFirmToEquityFirmDTO(EquityFirm equityFirm, EquityFirmConvertCriteriaDTO convertCriteria) {
		
		EquityFirmDTO equityFirmDTO = new EquityFirmDTO();
		
		equityFirmDTO.setEquityFirmId(equityFirm.getEquityFirmId());

	
		equityFirmDTO.setName(equityFirm.getName());

	
		equityFirmDTO.setFoundingDate(equityFirm.getFoundingDate());

	
		equityFirmDTO.setHeadquarters(equityFirm.getHeadquarters());

	

		
		return equityFirmDTO;
	}

	public ResultDTO updateEquityFirm(EquityFirmDTO equityFirmDTO, RequestDTO requestDTO) {
		
		EquityFirm equityFirm = equityFirmDao.getById(equityFirmDTO.getEquityFirmId());

		equityFirm.setEquityFirmId(ControllerUtils.setValue(equityFirm.getEquityFirmId(), equityFirmDTO.getEquityFirmId()));

		equityFirm.setName(ControllerUtils.setValue(equityFirm.getName(), equityFirmDTO.getName()));

		equityFirm.setFoundingDate(ControllerUtils.setValue(equityFirm.getFoundingDate(), equityFirmDTO.getFoundingDate()));

		equityFirm.setHeadquarters(ControllerUtils.setValue(equityFirm.getHeadquarters(), equityFirmDTO.getHeadquarters()));



        equityFirm = equityFirmDao.save(equityFirm);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public EquityFirmDTO getEquityFirmDTOById(Integer equityFirmId) {
	
		EquityFirm equityFirm = equityFirmDao.getById(equityFirmId);
			
		
		EquityFirmConvertCriteriaDTO convertCriteria = new EquityFirmConvertCriteriaDTO();
		return(this.convertEquityFirmToEquityFirmDTO(equityFirm,convertCriteria));
	}







}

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
import com.northstarcapital.dao.LegalEntityDAO;
import com.northstarcapital.domain.LegalEntity;
import com.northstarcapital.dto.LegalEntityDTO;
import com.northstarcapital.dto.LegalEntitySearchDTO;
import com.northstarcapital.dto.LegalEntityPageDTO;
import com.northstarcapital.dto.LegalEntityConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.LegalEntityService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class LegalEntityServiceImpl extends GenericServiceImpl<LegalEntity, Integer> implements LegalEntityService {

    private final static Logger logger = LoggerFactory.getLogger(LegalEntityServiceImpl.class);

	@Autowired
	LegalEntityDAO legalEntityDao;

	


	@Override
	public GenericDAO<LegalEntity, Integer> getDAO() {
		return (GenericDAO<LegalEntity, Integer>) legalEntityDao;
	}
	
	public List<LegalEntity> findAll () {
		List<LegalEntity> legalEntitys = legalEntityDao.findAll();
		
		return legalEntitys;	
		
	}

	public ResultDTO addLegalEntity(LegalEntityDTO legalEntityDTO, RequestDTO requestDTO) {

		LegalEntity legalEntity = new LegalEntity();

		legalEntity.setLegalEntityId(legalEntityDTO.getLegalEntityId());


		legalEntity.setName(legalEntityDTO.getName());


		legalEntity.setFormationDate(legalEntityDTO.getFormationDate());


		legalEntity.setJurisdiction(legalEntityDTO.getJurisdiction());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		legalEntity = legalEntityDao.save(legalEntity);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<LegalEntity> getAllLegalEntitys(Pageable pageable) {
		return legalEntityDao.findAll(pageable);
	}

	public Page<LegalEntity> getAllLegalEntitys(Specification<LegalEntity> spec, Pageable pageable) {
		return legalEntityDao.findAll(spec, pageable);
	}

	public ResponseEntity<LegalEntityPageDTO> getLegalEntitys(LegalEntitySearchDTO legalEntitySearchDTO) {
	
			Integer legalEntityId = legalEntitySearchDTO.getLegalEntityId(); 
 			String name = legalEntitySearchDTO.getName(); 
   			String jurisdiction = legalEntitySearchDTO.getJurisdiction(); 
 			String sortBy = legalEntitySearchDTO.getSortBy();
			String sortOrder = legalEntitySearchDTO.getSortOrder();
			String searchQuery = legalEntitySearchDTO.getSearchQuery();
			Integer page = legalEntitySearchDTO.getPage();
			Integer size = legalEntitySearchDTO.getSize();

	        Specification<LegalEntity> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, legalEntityId, "legalEntityId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
 			
			spec = ControllerUtils.andIfNecessary(spec, jurisdiction, "jurisdiction"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("jurisdiction")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<LegalEntity> legalEntitys = this.getAllLegalEntitys(spec, pageable);
		
		//System.out.println(String.valueOf(legalEntitys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(legalEntitys.getTotalPages()));
		
		List<LegalEntity> legalEntitysList = legalEntitys.getContent();
		
		LegalEntityConvertCriteriaDTO convertCriteria = new LegalEntityConvertCriteriaDTO();
		List<LegalEntityDTO> legalEntityDTOs = this.convertLegalEntitysToLegalEntityDTOs(legalEntitysList,convertCriteria);
		
		LegalEntityPageDTO legalEntityPageDTO = new LegalEntityPageDTO();
		legalEntityPageDTO.setLegalEntitys(legalEntityDTOs);
		legalEntityPageDTO.setTotalElements(legalEntitys.getTotalElements());
		return ResponseEntity.ok(legalEntityPageDTO);
	}

	public List<LegalEntityDTO> convertLegalEntitysToLegalEntityDTOs(List<LegalEntity> legalEntitys, LegalEntityConvertCriteriaDTO convertCriteria) {
		
		List<LegalEntityDTO> legalEntityDTOs = new ArrayList<LegalEntityDTO>();
		
		for (LegalEntity legalEntity : legalEntitys) {
			legalEntityDTOs.add(convertLegalEntityToLegalEntityDTO(legalEntity,convertCriteria));
		}
		
		return legalEntityDTOs;

	}
	
	public LegalEntityDTO convertLegalEntityToLegalEntityDTO(LegalEntity legalEntity, LegalEntityConvertCriteriaDTO convertCriteria) {
		
		LegalEntityDTO legalEntityDTO = new LegalEntityDTO();
		
		legalEntityDTO.setLegalEntityId(legalEntity.getLegalEntityId());

	
		legalEntityDTO.setName(legalEntity.getName());

	
		legalEntityDTO.setFormationDate(legalEntity.getFormationDate());

	
		legalEntityDTO.setJurisdiction(legalEntity.getJurisdiction());

	

		
		return legalEntityDTO;
	}

	public ResultDTO updateLegalEntity(LegalEntityDTO legalEntityDTO, RequestDTO requestDTO) {
		
		LegalEntity legalEntity = legalEntityDao.getById(legalEntityDTO.getLegalEntityId());

		legalEntity.setLegalEntityId(ControllerUtils.setValue(legalEntity.getLegalEntityId(), legalEntityDTO.getLegalEntityId()));

		legalEntity.setName(ControllerUtils.setValue(legalEntity.getName(), legalEntityDTO.getName()));

		legalEntity.setFormationDate(ControllerUtils.setValue(legalEntity.getFormationDate(), legalEntityDTO.getFormationDate()));

		legalEntity.setJurisdiction(ControllerUtils.setValue(legalEntity.getJurisdiction(), legalEntityDTO.getJurisdiction()));



        legalEntity = legalEntityDao.save(legalEntity);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public LegalEntityDTO getLegalEntityDTOById(Integer legalEntityId) {
	
		LegalEntity legalEntity = legalEntityDao.getById(legalEntityId);
			
		
		LegalEntityConvertCriteriaDTO convertCriteria = new LegalEntityConvertCriteriaDTO();
		return(this.convertLegalEntityToLegalEntityDTO(legalEntity,convertCriteria));
	}







}

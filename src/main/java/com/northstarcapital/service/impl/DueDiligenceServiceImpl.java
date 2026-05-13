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
import com.northstarcapital.dao.DueDiligenceDAO;
import com.northstarcapital.domain.DueDiligence;
import com.northstarcapital.dto.DueDiligenceDTO;
import com.northstarcapital.dto.DueDiligenceSearchDTO;
import com.northstarcapital.dto.DueDiligencePageDTO;
import com.northstarcapital.dto.DueDiligenceConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.DueDiligenceService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class DueDiligenceServiceImpl extends GenericServiceImpl<DueDiligence, Integer> implements DueDiligenceService {

    private final static Logger logger = LoggerFactory.getLogger(DueDiligenceServiceImpl.class);

	@Autowired
	DueDiligenceDAO dueDiligenceDao;

	


	@Override
	public GenericDAO<DueDiligence, Integer> getDAO() {
		return (GenericDAO<DueDiligence, Integer>) dueDiligenceDao;
	}
	
	public List<DueDiligence> findAll () {
		List<DueDiligence> dueDiligences = dueDiligenceDao.findAll();
		
		return dueDiligences;	
		
	}

	public ResultDTO addDueDiligence(DueDiligenceDTO dueDiligenceDTO, RequestDTO requestDTO) {

		DueDiligence dueDiligence = new DueDiligence();

		dueDiligence.setDueDiligenceId(dueDiligenceDTO.getDueDiligenceId());


		dueDiligence.setReportDate(dueDiligenceDTO.getReportDate());


		dueDiligence.setFindings(dueDiligenceDTO.getFindings());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		dueDiligence = dueDiligenceDao.save(dueDiligence);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<DueDiligence> getAllDueDiligences(Pageable pageable) {
		return dueDiligenceDao.findAll(pageable);
	}

	public Page<DueDiligence> getAllDueDiligences(Specification<DueDiligence> spec, Pageable pageable) {
		return dueDiligenceDao.findAll(spec, pageable);
	}

	public ResponseEntity<DueDiligencePageDTO> getDueDiligences(DueDiligenceSearchDTO dueDiligenceSearchDTO) {
	
			Integer dueDiligenceId = dueDiligenceSearchDTO.getDueDiligenceId(); 
   			String findings = dueDiligenceSearchDTO.getFindings(); 
 			String sortBy = dueDiligenceSearchDTO.getSortBy();
			String sortOrder = dueDiligenceSearchDTO.getSortOrder();
			String searchQuery = dueDiligenceSearchDTO.getSearchQuery();
			Integer page = dueDiligenceSearchDTO.getPage();
			Integer size = dueDiligenceSearchDTO.getSize();

	        Specification<DueDiligence> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, dueDiligenceId, "dueDiligenceId"); 
			
 			
			spec = ControllerUtils.andIfNecessary(spec, findings, "findings"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("findings")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<DueDiligence> dueDiligences = this.getAllDueDiligences(spec, pageable);
		
		//System.out.println(String.valueOf(dueDiligences.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(dueDiligences.getTotalPages()));
		
		List<DueDiligence> dueDiligencesList = dueDiligences.getContent();
		
		DueDiligenceConvertCriteriaDTO convertCriteria = new DueDiligenceConvertCriteriaDTO();
		List<DueDiligenceDTO> dueDiligenceDTOs = this.convertDueDiligencesToDueDiligenceDTOs(dueDiligencesList,convertCriteria);
		
		DueDiligencePageDTO dueDiligencePageDTO = new DueDiligencePageDTO();
		dueDiligencePageDTO.setDueDiligences(dueDiligenceDTOs);
		dueDiligencePageDTO.setTotalElements(dueDiligences.getTotalElements());
		return ResponseEntity.ok(dueDiligencePageDTO);
	}

	public List<DueDiligenceDTO> convertDueDiligencesToDueDiligenceDTOs(List<DueDiligence> dueDiligences, DueDiligenceConvertCriteriaDTO convertCriteria) {
		
		List<DueDiligenceDTO> dueDiligenceDTOs = new ArrayList<DueDiligenceDTO>();
		
		for (DueDiligence dueDiligence : dueDiligences) {
			dueDiligenceDTOs.add(convertDueDiligenceToDueDiligenceDTO(dueDiligence,convertCriteria));
		}
		
		return dueDiligenceDTOs;

	}
	
	public DueDiligenceDTO convertDueDiligenceToDueDiligenceDTO(DueDiligence dueDiligence, DueDiligenceConvertCriteriaDTO convertCriteria) {
		
		DueDiligenceDTO dueDiligenceDTO = new DueDiligenceDTO();
		
		dueDiligenceDTO.setDueDiligenceId(dueDiligence.getDueDiligenceId());

	
		dueDiligenceDTO.setReportDate(dueDiligence.getReportDate());

	
		dueDiligenceDTO.setFindings(dueDiligence.getFindings());

	

		
		return dueDiligenceDTO;
	}

	public ResultDTO updateDueDiligence(DueDiligenceDTO dueDiligenceDTO, RequestDTO requestDTO) {
		
		DueDiligence dueDiligence = dueDiligenceDao.getById(dueDiligenceDTO.getDueDiligenceId());

		dueDiligence.setDueDiligenceId(ControllerUtils.setValue(dueDiligence.getDueDiligenceId(), dueDiligenceDTO.getDueDiligenceId()));

		dueDiligence.setReportDate(ControllerUtils.setValue(dueDiligence.getReportDate(), dueDiligenceDTO.getReportDate()));

		dueDiligence.setFindings(ControllerUtils.setValue(dueDiligence.getFindings(), dueDiligenceDTO.getFindings()));



        dueDiligence = dueDiligenceDao.save(dueDiligence);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public DueDiligenceDTO getDueDiligenceDTOById(Integer dueDiligenceId) {
	
		DueDiligence dueDiligence = dueDiligenceDao.getById(dueDiligenceId);
			
		
		DueDiligenceConvertCriteriaDTO convertCriteria = new DueDiligenceConvertCriteriaDTO();
		return(this.convertDueDiligenceToDueDiligenceDTO(dueDiligence,convertCriteria));
	}







}

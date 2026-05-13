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
import com.northstarcapital.dao.AuditorDAO;
import com.northstarcapital.domain.Auditor;
import com.northstarcapital.dto.AuditorDTO;
import com.northstarcapital.dto.AuditorSearchDTO;
import com.northstarcapital.dto.AuditorPageDTO;
import com.northstarcapital.dto.AuditorConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.AuditorService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class AuditorServiceImpl extends GenericServiceImpl<Auditor, Integer> implements AuditorService {

    private final static Logger logger = LoggerFactory.getLogger(AuditorServiceImpl.class);

	@Autowired
	AuditorDAO auditorDao;

	


	@Override
	public GenericDAO<Auditor, Integer> getDAO() {
		return (GenericDAO<Auditor, Integer>) auditorDao;
	}
	
	public List<Auditor> findAll () {
		List<Auditor> auditors = auditorDao.findAll();
		
		return auditors;	
		
	}

	public ResultDTO addAuditor(AuditorDTO auditorDTO, RequestDTO requestDTO) {

		Auditor auditor = new Auditor();

		auditor.setAuditorId(auditorDTO.getAuditorId());


		auditor.setName(auditorDTO.getName());


		auditor.setAuditFirm(auditorDTO.getAuditFirm());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		auditor = auditorDao.save(auditor);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Auditor> getAllAuditors(Pageable pageable) {
		return auditorDao.findAll(pageable);
	}

	public Page<Auditor> getAllAuditors(Specification<Auditor> spec, Pageable pageable) {
		return auditorDao.findAll(spec, pageable);
	}

	public ResponseEntity<AuditorPageDTO> getAuditors(AuditorSearchDTO auditorSearchDTO) {
	
			Integer auditorId = auditorSearchDTO.getAuditorId(); 
 			String name = auditorSearchDTO.getName(); 
 			String auditFirm = auditorSearchDTO.getAuditFirm(); 
 			String sortBy = auditorSearchDTO.getSortBy();
			String sortOrder = auditorSearchDTO.getSortOrder();
			String searchQuery = auditorSearchDTO.getSearchQuery();
			Integer page = auditorSearchDTO.getPage();
			Integer size = auditorSearchDTO.getSize();

	        Specification<Auditor> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, auditorId, "auditorId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, auditFirm, "auditFirm"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("auditFirm")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Auditor> auditors = this.getAllAuditors(spec, pageable);
		
		//System.out.println(String.valueOf(auditors.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(auditors.getTotalPages()));
		
		List<Auditor> auditorsList = auditors.getContent();
		
		AuditorConvertCriteriaDTO convertCriteria = new AuditorConvertCriteriaDTO();
		List<AuditorDTO> auditorDTOs = this.convertAuditorsToAuditorDTOs(auditorsList,convertCriteria);
		
		AuditorPageDTO auditorPageDTO = new AuditorPageDTO();
		auditorPageDTO.setAuditors(auditorDTOs);
		auditorPageDTO.setTotalElements(auditors.getTotalElements());
		return ResponseEntity.ok(auditorPageDTO);
	}

	public List<AuditorDTO> convertAuditorsToAuditorDTOs(List<Auditor> auditors, AuditorConvertCriteriaDTO convertCriteria) {
		
		List<AuditorDTO> auditorDTOs = new ArrayList<AuditorDTO>();
		
		for (Auditor auditor : auditors) {
			auditorDTOs.add(convertAuditorToAuditorDTO(auditor,convertCriteria));
		}
		
		return auditorDTOs;

	}
	
	public AuditorDTO convertAuditorToAuditorDTO(Auditor auditor, AuditorConvertCriteriaDTO convertCriteria) {
		
		AuditorDTO auditorDTO = new AuditorDTO();
		
		auditorDTO.setAuditorId(auditor.getAuditorId());

	
		auditorDTO.setName(auditor.getName());

	
		auditorDTO.setAuditFirm(auditor.getAuditFirm());

	

		
		return auditorDTO;
	}

	public ResultDTO updateAuditor(AuditorDTO auditorDTO, RequestDTO requestDTO) {
		
		Auditor auditor = auditorDao.getById(auditorDTO.getAuditorId());

		auditor.setAuditorId(ControllerUtils.setValue(auditor.getAuditorId(), auditorDTO.getAuditorId()));

		auditor.setName(ControllerUtils.setValue(auditor.getName(), auditorDTO.getName()));

		auditor.setAuditFirm(ControllerUtils.setValue(auditor.getAuditFirm(), auditorDTO.getAuditFirm()));



        auditor = auditorDao.save(auditor);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AuditorDTO getAuditorDTOById(Integer auditorId) {
	
		Auditor auditor = auditorDao.getById(auditorId);
			
		
		AuditorConvertCriteriaDTO convertCriteria = new AuditorConvertCriteriaDTO();
		return(this.convertAuditorToAuditorDTO(auditor,convertCriteria));
	}







}

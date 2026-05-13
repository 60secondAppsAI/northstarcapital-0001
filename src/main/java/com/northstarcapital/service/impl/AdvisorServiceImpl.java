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
import com.northstarcapital.dao.AdvisorDAO;
import com.northstarcapital.domain.Advisor;
import com.northstarcapital.dto.AdvisorDTO;
import com.northstarcapital.dto.AdvisorSearchDTO;
import com.northstarcapital.dto.AdvisorPageDTO;
import com.northstarcapital.dto.AdvisorConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.AdvisorService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class AdvisorServiceImpl extends GenericServiceImpl<Advisor, Integer> implements AdvisorService {

    private final static Logger logger = LoggerFactory.getLogger(AdvisorServiceImpl.class);

	@Autowired
	AdvisorDAO advisorDao;

	


	@Override
	public GenericDAO<Advisor, Integer> getDAO() {
		return (GenericDAO<Advisor, Integer>) advisorDao;
	}
	
	public List<Advisor> findAll () {
		List<Advisor> advisors = advisorDao.findAll();
		
		return advisors;	
		
	}

	public ResultDTO addAdvisor(AdvisorDTO advisorDTO, RequestDTO requestDTO) {

		Advisor advisor = new Advisor();

		advisor.setAdvisorId(advisorDTO.getAdvisorId());


		advisor.setName(advisorDTO.getName());


		advisor.setExpertise(advisorDTO.getExpertise());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		advisor = advisorDao.save(advisor);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Advisor> getAllAdvisors(Pageable pageable) {
		return advisorDao.findAll(pageable);
	}

	public Page<Advisor> getAllAdvisors(Specification<Advisor> spec, Pageable pageable) {
		return advisorDao.findAll(spec, pageable);
	}

	public ResponseEntity<AdvisorPageDTO> getAdvisors(AdvisorSearchDTO advisorSearchDTO) {
	
			Integer advisorId = advisorSearchDTO.getAdvisorId(); 
 			String name = advisorSearchDTO.getName(); 
 			String expertise = advisorSearchDTO.getExpertise(); 
 			String sortBy = advisorSearchDTO.getSortBy();
			String sortOrder = advisorSearchDTO.getSortOrder();
			String searchQuery = advisorSearchDTO.getSearchQuery();
			Integer page = advisorSearchDTO.getPage();
			Integer size = advisorSearchDTO.getSize();

	        Specification<Advisor> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, advisorId, "advisorId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, expertise, "expertise"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("expertise")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Advisor> advisors = this.getAllAdvisors(spec, pageable);
		
		//System.out.println(String.valueOf(advisors.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(advisors.getTotalPages()));
		
		List<Advisor> advisorsList = advisors.getContent();
		
		AdvisorConvertCriteriaDTO convertCriteria = new AdvisorConvertCriteriaDTO();
		List<AdvisorDTO> advisorDTOs = this.convertAdvisorsToAdvisorDTOs(advisorsList,convertCriteria);
		
		AdvisorPageDTO advisorPageDTO = new AdvisorPageDTO();
		advisorPageDTO.setAdvisors(advisorDTOs);
		advisorPageDTO.setTotalElements(advisors.getTotalElements());
		return ResponseEntity.ok(advisorPageDTO);
	}

	public List<AdvisorDTO> convertAdvisorsToAdvisorDTOs(List<Advisor> advisors, AdvisorConvertCriteriaDTO convertCriteria) {
		
		List<AdvisorDTO> advisorDTOs = new ArrayList<AdvisorDTO>();
		
		for (Advisor advisor : advisors) {
			advisorDTOs.add(convertAdvisorToAdvisorDTO(advisor,convertCriteria));
		}
		
		return advisorDTOs;

	}
	
	public AdvisorDTO convertAdvisorToAdvisorDTO(Advisor advisor, AdvisorConvertCriteriaDTO convertCriteria) {
		
		AdvisorDTO advisorDTO = new AdvisorDTO();
		
		advisorDTO.setAdvisorId(advisor.getAdvisorId());

	
		advisorDTO.setName(advisor.getName());

	
		advisorDTO.setExpertise(advisor.getExpertise());

	

		
		return advisorDTO;
	}

	public ResultDTO updateAdvisor(AdvisorDTO advisorDTO, RequestDTO requestDTO) {
		
		Advisor advisor = advisorDao.getById(advisorDTO.getAdvisorId());

		advisor.setAdvisorId(ControllerUtils.setValue(advisor.getAdvisorId(), advisorDTO.getAdvisorId()));

		advisor.setName(ControllerUtils.setValue(advisor.getName(), advisorDTO.getName()));

		advisor.setExpertise(ControllerUtils.setValue(advisor.getExpertise(), advisorDTO.getExpertise()));



        advisor = advisorDao.save(advisor);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AdvisorDTO getAdvisorDTOById(Integer advisorId) {
	
		Advisor advisor = advisorDao.getById(advisorId);
			
		
		AdvisorConvertCriteriaDTO convertCriteria = new AdvisorConvertCriteriaDTO();
		return(this.convertAdvisorToAdvisorDTO(advisor,convertCriteria));
	}







}

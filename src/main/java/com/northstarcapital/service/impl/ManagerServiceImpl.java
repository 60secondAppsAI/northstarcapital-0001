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
import com.northstarcapital.dao.ManagerDAO;
import com.northstarcapital.domain.Manager;
import com.northstarcapital.dto.ManagerDTO;
import com.northstarcapital.dto.ManagerSearchDTO;
import com.northstarcapital.dto.ManagerPageDTO;
import com.northstarcapital.dto.ManagerConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.ManagerService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class ManagerServiceImpl extends GenericServiceImpl<Manager, Integer> implements ManagerService {

    private final static Logger logger = LoggerFactory.getLogger(ManagerServiceImpl.class);

	@Autowired
	ManagerDAO managerDao;

	


	@Override
	public GenericDAO<Manager, Integer> getDAO() {
		return (GenericDAO<Manager, Integer>) managerDao;
	}
	
	public List<Manager> findAll () {
		List<Manager> managers = managerDao.findAll();
		
		return managers;	
		
	}

	public ResultDTO addManager(ManagerDTO managerDTO, RequestDTO requestDTO) {

		Manager manager = new Manager();

		manager.setManagerId(managerDTO.getManagerId());


		manager.setName(managerDTO.getName());


		manager.setExperienceYears(managerDTO.getExperienceYears());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		manager = managerDao.save(manager);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Manager> getAllManagers(Pageable pageable) {
		return managerDao.findAll(pageable);
	}

	public Page<Manager> getAllManagers(Specification<Manager> spec, Pageable pageable) {
		return managerDao.findAll(spec, pageable);
	}

	public ResponseEntity<ManagerPageDTO> getManagers(ManagerSearchDTO managerSearchDTO) {
	
			Integer managerId = managerSearchDTO.getManagerId(); 
 			String name = managerSearchDTO.getName(); 
  			String sortBy = managerSearchDTO.getSortBy();
			String sortOrder = managerSearchDTO.getSortOrder();
			String searchQuery = managerSearchDTO.getSearchQuery();
			Integer page = managerSearchDTO.getPage();
			Integer size = managerSearchDTO.getSize();

	        Specification<Manager> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, managerId, "managerId"); 
			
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

		Page<Manager> managers = this.getAllManagers(spec, pageable);
		
		//System.out.println(String.valueOf(managers.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(managers.getTotalPages()));
		
		List<Manager> managersList = managers.getContent();
		
		ManagerConvertCriteriaDTO convertCriteria = new ManagerConvertCriteriaDTO();
		List<ManagerDTO> managerDTOs = this.convertManagersToManagerDTOs(managersList,convertCriteria);
		
		ManagerPageDTO managerPageDTO = new ManagerPageDTO();
		managerPageDTO.setManagers(managerDTOs);
		managerPageDTO.setTotalElements(managers.getTotalElements());
		return ResponseEntity.ok(managerPageDTO);
	}

	public List<ManagerDTO> convertManagersToManagerDTOs(List<Manager> managers, ManagerConvertCriteriaDTO convertCriteria) {
		
		List<ManagerDTO> managerDTOs = new ArrayList<ManagerDTO>();
		
		for (Manager manager : managers) {
			managerDTOs.add(convertManagerToManagerDTO(manager,convertCriteria));
		}
		
		return managerDTOs;

	}
	
	public ManagerDTO convertManagerToManagerDTO(Manager manager, ManagerConvertCriteriaDTO convertCriteria) {
		
		ManagerDTO managerDTO = new ManagerDTO();
		
		managerDTO.setManagerId(manager.getManagerId());

	
		managerDTO.setName(manager.getName());

	
		managerDTO.setExperienceYears(manager.getExperienceYears());

	

		
		return managerDTO;
	}

	public ResultDTO updateManager(ManagerDTO managerDTO, RequestDTO requestDTO) {
		
		Manager manager = managerDao.getById(managerDTO.getManagerId());

		manager.setManagerId(ControllerUtils.setValue(manager.getManagerId(), managerDTO.getManagerId()));

		manager.setName(ControllerUtils.setValue(manager.getName(), managerDTO.getName()));

		manager.setExperienceYears(ControllerUtils.setValue(manager.getExperienceYears(), managerDTO.getExperienceYears()));



        manager = managerDao.save(manager);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ManagerDTO getManagerDTOById(Integer managerId) {
	
		Manager manager = managerDao.getById(managerId);
			
		
		ManagerConvertCriteriaDTO convertCriteria = new ManagerConvertCriteriaDTO();
		return(this.convertManagerToManagerDTO(manager,convertCriteria));
	}







}

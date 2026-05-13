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
import com.northstarcapital.dao.FundManagerDAO;
import com.northstarcapital.domain.FundManager;
import com.northstarcapital.dto.FundManagerDTO;
import com.northstarcapital.dto.FundManagerSearchDTO;
import com.northstarcapital.dto.FundManagerPageDTO;
import com.northstarcapital.dto.FundManagerConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.FundManagerService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class FundManagerServiceImpl extends GenericServiceImpl<FundManager, Integer> implements FundManagerService {

    private final static Logger logger = LoggerFactory.getLogger(FundManagerServiceImpl.class);

	@Autowired
	FundManagerDAO fundManagerDao;

	


	@Override
	public GenericDAO<FundManager, Integer> getDAO() {
		return (GenericDAO<FundManager, Integer>) fundManagerDao;
	}
	
	public List<FundManager> findAll () {
		List<FundManager> fundManagers = fundManagerDao.findAll();
		
		return fundManagers;	
		
	}

	public ResultDTO addFundManager(FundManagerDTO fundManagerDTO, RequestDTO requestDTO) {

		FundManager fundManager = new FundManager();

		fundManager.setFundManagerId(fundManagerDTO.getFundManagerId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		fundManager = fundManagerDao.save(fundManager);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<FundManager> getAllFundManagers(Pageable pageable) {
		return fundManagerDao.findAll(pageable);
	}

	public Page<FundManager> getAllFundManagers(Specification<FundManager> spec, Pageable pageable) {
		return fundManagerDao.findAll(spec, pageable);
	}

	public ResponseEntity<FundManagerPageDTO> getFundManagers(FundManagerSearchDTO fundManagerSearchDTO) {
	
			Integer fundManagerId = fundManagerSearchDTO.getFundManagerId(); 
 			String sortBy = fundManagerSearchDTO.getSortBy();
			String sortOrder = fundManagerSearchDTO.getSortOrder();
			String searchQuery = fundManagerSearchDTO.getSearchQuery();
			Integer page = fundManagerSearchDTO.getPage();
			Integer size = fundManagerSearchDTO.getSize();

	        Specification<FundManager> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, fundManagerId, "fundManagerId"); 
			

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

		Page<FundManager> fundManagers = this.getAllFundManagers(spec, pageable);
		
		//System.out.println(String.valueOf(fundManagers.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(fundManagers.getTotalPages()));
		
		List<FundManager> fundManagersList = fundManagers.getContent();
		
		FundManagerConvertCriteriaDTO convertCriteria = new FundManagerConvertCriteriaDTO();
		List<FundManagerDTO> fundManagerDTOs = this.convertFundManagersToFundManagerDTOs(fundManagersList,convertCriteria);
		
		FundManagerPageDTO fundManagerPageDTO = new FundManagerPageDTO();
		fundManagerPageDTO.setFundManagers(fundManagerDTOs);
		fundManagerPageDTO.setTotalElements(fundManagers.getTotalElements());
		return ResponseEntity.ok(fundManagerPageDTO);
	}

	public List<FundManagerDTO> convertFundManagersToFundManagerDTOs(List<FundManager> fundManagers, FundManagerConvertCriteriaDTO convertCriteria) {
		
		List<FundManagerDTO> fundManagerDTOs = new ArrayList<FundManagerDTO>();
		
		for (FundManager fundManager : fundManagers) {
			fundManagerDTOs.add(convertFundManagerToFundManagerDTO(fundManager,convertCriteria));
		}
		
		return fundManagerDTOs;

	}
	
	public FundManagerDTO convertFundManagerToFundManagerDTO(FundManager fundManager, FundManagerConvertCriteriaDTO convertCriteria) {
		
		FundManagerDTO fundManagerDTO = new FundManagerDTO();
		
		fundManagerDTO.setFundManagerId(fundManager.getFundManagerId());

	

		
		return fundManagerDTO;
	}

	public ResultDTO updateFundManager(FundManagerDTO fundManagerDTO, RequestDTO requestDTO) {
		
		FundManager fundManager = fundManagerDao.getById(fundManagerDTO.getFundManagerId());

		fundManager.setFundManagerId(ControllerUtils.setValue(fundManager.getFundManagerId(), fundManagerDTO.getFundManagerId()));



        fundManager = fundManagerDao.save(fundManager);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public FundManagerDTO getFundManagerDTOById(Integer fundManagerId) {
	
		FundManager fundManager = fundManagerDao.getById(fundManagerId);
			
		
		FundManagerConvertCriteriaDTO convertCriteria = new FundManagerConvertCriteriaDTO();
		return(this.convertFundManagerToFundManagerDTO(fundManager,convertCriteria));
	}







}

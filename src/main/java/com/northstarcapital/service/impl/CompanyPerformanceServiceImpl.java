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
import com.northstarcapital.dao.CompanyPerformanceDAO;
import com.northstarcapital.domain.CompanyPerformance;
import com.northstarcapital.dto.CompanyPerformanceDTO;
import com.northstarcapital.dto.CompanyPerformanceSearchDTO;
import com.northstarcapital.dto.CompanyPerformancePageDTO;
import com.northstarcapital.dto.CompanyPerformanceConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.CompanyPerformanceService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class CompanyPerformanceServiceImpl extends GenericServiceImpl<CompanyPerformance, Integer> implements CompanyPerformanceService {

    private final static Logger logger = LoggerFactory.getLogger(CompanyPerformanceServiceImpl.class);

	@Autowired
	CompanyPerformanceDAO companyPerformanceDao;

	


	@Override
	public GenericDAO<CompanyPerformance, Integer> getDAO() {
		return (GenericDAO<CompanyPerformance, Integer>) companyPerformanceDao;
	}
	
	public List<CompanyPerformance> findAll () {
		List<CompanyPerformance> companyPerformances = companyPerformanceDao.findAll();
		
		return companyPerformances;	
		
	}

	public ResultDTO addCompanyPerformance(CompanyPerformanceDTO companyPerformanceDTO, RequestDTO requestDTO) {

		CompanyPerformance companyPerformance = new CompanyPerformance();

		companyPerformance.setCompanyPerformanceId(companyPerformanceDTO.getCompanyPerformanceId());


		companyPerformance.setDate(companyPerformanceDTO.getDate());


		companyPerformance.setRevenue(companyPerformanceDTO.getRevenue());


		companyPerformance.setProfit(companyPerformanceDTO.getProfit());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		companyPerformance = companyPerformanceDao.save(companyPerformance);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<CompanyPerformance> getAllCompanyPerformances(Pageable pageable) {
		return companyPerformanceDao.findAll(pageable);
	}

	public Page<CompanyPerformance> getAllCompanyPerformances(Specification<CompanyPerformance> spec, Pageable pageable) {
		return companyPerformanceDao.findAll(spec, pageable);
	}

	public ResponseEntity<CompanyPerformancePageDTO> getCompanyPerformances(CompanyPerformanceSearchDTO companyPerformanceSearchDTO) {
	
			Integer companyPerformanceId = companyPerformanceSearchDTO.getCompanyPerformanceId(); 
     			String sortBy = companyPerformanceSearchDTO.getSortBy();
			String sortOrder = companyPerformanceSearchDTO.getSortOrder();
			String searchQuery = companyPerformanceSearchDTO.getSearchQuery();
			Integer page = companyPerformanceSearchDTO.getPage();
			Integer size = companyPerformanceSearchDTO.getSize();

	        Specification<CompanyPerformance> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, companyPerformanceId, "companyPerformanceId"); 
			
 			
			
			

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

		Page<CompanyPerformance> companyPerformances = this.getAllCompanyPerformances(spec, pageable);
		
		//System.out.println(String.valueOf(companyPerformances.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(companyPerformances.getTotalPages()));
		
		List<CompanyPerformance> companyPerformancesList = companyPerformances.getContent();
		
		CompanyPerformanceConvertCriteriaDTO convertCriteria = new CompanyPerformanceConvertCriteriaDTO();
		List<CompanyPerformanceDTO> companyPerformanceDTOs = this.convertCompanyPerformancesToCompanyPerformanceDTOs(companyPerformancesList,convertCriteria);
		
		CompanyPerformancePageDTO companyPerformancePageDTO = new CompanyPerformancePageDTO();
		companyPerformancePageDTO.setCompanyPerformances(companyPerformanceDTOs);
		companyPerformancePageDTO.setTotalElements(companyPerformances.getTotalElements());
		return ResponseEntity.ok(companyPerformancePageDTO);
	}

	public List<CompanyPerformanceDTO> convertCompanyPerformancesToCompanyPerformanceDTOs(List<CompanyPerformance> companyPerformances, CompanyPerformanceConvertCriteriaDTO convertCriteria) {
		
		List<CompanyPerformanceDTO> companyPerformanceDTOs = new ArrayList<CompanyPerformanceDTO>();
		
		for (CompanyPerformance companyPerformance : companyPerformances) {
			companyPerformanceDTOs.add(convertCompanyPerformanceToCompanyPerformanceDTO(companyPerformance,convertCriteria));
		}
		
		return companyPerformanceDTOs;

	}
	
	public CompanyPerformanceDTO convertCompanyPerformanceToCompanyPerformanceDTO(CompanyPerformance companyPerformance, CompanyPerformanceConvertCriteriaDTO convertCriteria) {
		
		CompanyPerformanceDTO companyPerformanceDTO = new CompanyPerformanceDTO();
		
		companyPerformanceDTO.setCompanyPerformanceId(companyPerformance.getCompanyPerformanceId());

	
		companyPerformanceDTO.setDate(companyPerformance.getDate());

	
		companyPerformanceDTO.setRevenue(companyPerformance.getRevenue());

	
		companyPerformanceDTO.setProfit(companyPerformance.getProfit());

	

		
		return companyPerformanceDTO;
	}

	public ResultDTO updateCompanyPerformance(CompanyPerformanceDTO companyPerformanceDTO, RequestDTO requestDTO) {
		
		CompanyPerformance companyPerformance = companyPerformanceDao.getById(companyPerformanceDTO.getCompanyPerformanceId());

		companyPerformance.setCompanyPerformanceId(ControllerUtils.setValue(companyPerformance.getCompanyPerformanceId(), companyPerformanceDTO.getCompanyPerformanceId()));

		companyPerformance.setDate(ControllerUtils.setValue(companyPerformance.getDate(), companyPerformanceDTO.getDate()));

		companyPerformance.setRevenue(ControllerUtils.setValue(companyPerformance.getRevenue(), companyPerformanceDTO.getRevenue()));

		companyPerformance.setProfit(ControllerUtils.setValue(companyPerformance.getProfit(), companyPerformanceDTO.getProfit()));



        companyPerformance = companyPerformanceDao.save(companyPerformance);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CompanyPerformanceDTO getCompanyPerformanceDTOById(Integer companyPerformanceId) {
	
		CompanyPerformance companyPerformance = companyPerformanceDao.getById(companyPerformanceId);
			
		
		CompanyPerformanceConvertCriteriaDTO convertCriteria = new CompanyPerformanceConvertCriteriaDTO();
		return(this.convertCompanyPerformanceToCompanyPerformanceDTO(companyPerformance,convertCriteria));
	}







}

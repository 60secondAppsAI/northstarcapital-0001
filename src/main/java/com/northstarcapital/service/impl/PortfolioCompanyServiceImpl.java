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
import com.northstarcapital.dao.PortfolioCompanyDAO;
import com.northstarcapital.domain.PortfolioCompany;
import com.northstarcapital.dto.PortfolioCompanyDTO;
import com.northstarcapital.dto.PortfolioCompanySearchDTO;
import com.northstarcapital.dto.PortfolioCompanyPageDTO;
import com.northstarcapital.dto.PortfolioCompanyConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.PortfolioCompanyService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class PortfolioCompanyServiceImpl extends GenericServiceImpl<PortfolioCompany, Integer> implements PortfolioCompanyService {

    private final static Logger logger = LoggerFactory.getLogger(PortfolioCompanyServiceImpl.class);

	@Autowired
	PortfolioCompanyDAO portfolioCompanyDao;

	


	@Override
	public GenericDAO<PortfolioCompany, Integer> getDAO() {
		return (GenericDAO<PortfolioCompany, Integer>) portfolioCompanyDao;
	}
	
	public List<PortfolioCompany> findAll () {
		List<PortfolioCompany> portfolioCompanys = portfolioCompanyDao.findAll();
		
		return portfolioCompanys;	
		
	}

	public ResultDTO addPortfolioCompany(PortfolioCompanyDTO portfolioCompanyDTO, RequestDTO requestDTO) {

		PortfolioCompany portfolioCompany = new PortfolioCompany();

		portfolioCompany.setPortfolioCompanyId(portfolioCompanyDTO.getPortfolioCompanyId());


		portfolioCompany.setName(portfolioCompanyDTO.getName());


		portfolioCompany.setIndustry(portfolioCompanyDTO.getIndustry());


		portfolioCompany.setDateAcquired(portfolioCompanyDTO.getDateAcquired());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		portfolioCompany = portfolioCompanyDao.save(portfolioCompany);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<PortfolioCompany> getAllPortfolioCompanys(Pageable pageable) {
		return portfolioCompanyDao.findAll(pageable);
	}

	public Page<PortfolioCompany> getAllPortfolioCompanys(Specification<PortfolioCompany> spec, Pageable pageable) {
		return portfolioCompanyDao.findAll(spec, pageable);
	}

	public ResponseEntity<PortfolioCompanyPageDTO> getPortfolioCompanys(PortfolioCompanySearchDTO portfolioCompanySearchDTO) {
	
			Integer portfolioCompanyId = portfolioCompanySearchDTO.getPortfolioCompanyId(); 
 			String name = portfolioCompanySearchDTO.getName(); 
 			String industry = portfolioCompanySearchDTO.getIndustry(); 
   			String sortBy = portfolioCompanySearchDTO.getSortBy();
			String sortOrder = portfolioCompanySearchDTO.getSortOrder();
			String searchQuery = portfolioCompanySearchDTO.getSearchQuery();
			Integer page = portfolioCompanySearchDTO.getPage();
			Integer size = portfolioCompanySearchDTO.getSize();

	        Specification<PortfolioCompany> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, portfolioCompanyId, "portfolioCompanyId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, industry, "industry"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("industry")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<PortfolioCompany> portfolioCompanys = this.getAllPortfolioCompanys(spec, pageable);
		
		//System.out.println(String.valueOf(portfolioCompanys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(portfolioCompanys.getTotalPages()));
		
		List<PortfolioCompany> portfolioCompanysList = portfolioCompanys.getContent();
		
		PortfolioCompanyConvertCriteriaDTO convertCriteria = new PortfolioCompanyConvertCriteriaDTO();
		List<PortfolioCompanyDTO> portfolioCompanyDTOs = this.convertPortfolioCompanysToPortfolioCompanyDTOs(portfolioCompanysList,convertCriteria);
		
		PortfolioCompanyPageDTO portfolioCompanyPageDTO = new PortfolioCompanyPageDTO();
		portfolioCompanyPageDTO.setPortfolioCompanys(portfolioCompanyDTOs);
		portfolioCompanyPageDTO.setTotalElements(portfolioCompanys.getTotalElements());
		return ResponseEntity.ok(portfolioCompanyPageDTO);
	}

	public List<PortfolioCompanyDTO> convertPortfolioCompanysToPortfolioCompanyDTOs(List<PortfolioCompany> portfolioCompanys, PortfolioCompanyConvertCriteriaDTO convertCriteria) {
		
		List<PortfolioCompanyDTO> portfolioCompanyDTOs = new ArrayList<PortfolioCompanyDTO>();
		
		for (PortfolioCompany portfolioCompany : portfolioCompanys) {
			portfolioCompanyDTOs.add(convertPortfolioCompanyToPortfolioCompanyDTO(portfolioCompany,convertCriteria));
		}
		
		return portfolioCompanyDTOs;

	}
	
	public PortfolioCompanyDTO convertPortfolioCompanyToPortfolioCompanyDTO(PortfolioCompany portfolioCompany, PortfolioCompanyConvertCriteriaDTO convertCriteria) {
		
		PortfolioCompanyDTO portfolioCompanyDTO = new PortfolioCompanyDTO();
		
		portfolioCompanyDTO.setPortfolioCompanyId(portfolioCompany.getPortfolioCompanyId());

	
		portfolioCompanyDTO.setName(portfolioCompany.getName());

	
		portfolioCompanyDTO.setIndustry(portfolioCompany.getIndustry());

	
		portfolioCompanyDTO.setDateAcquired(portfolioCompany.getDateAcquired());

	

		
		return portfolioCompanyDTO;
	}

	public ResultDTO updatePortfolioCompany(PortfolioCompanyDTO portfolioCompanyDTO, RequestDTO requestDTO) {
		
		PortfolioCompany portfolioCompany = portfolioCompanyDao.getById(portfolioCompanyDTO.getPortfolioCompanyId());

		portfolioCompany.setPortfolioCompanyId(ControllerUtils.setValue(portfolioCompany.getPortfolioCompanyId(), portfolioCompanyDTO.getPortfolioCompanyId()));

		portfolioCompany.setName(ControllerUtils.setValue(portfolioCompany.getName(), portfolioCompanyDTO.getName()));

		portfolioCompany.setIndustry(ControllerUtils.setValue(portfolioCompany.getIndustry(), portfolioCompanyDTO.getIndustry()));

		portfolioCompany.setDateAcquired(ControllerUtils.setValue(portfolioCompany.getDateAcquired(), portfolioCompanyDTO.getDateAcquired()));



        portfolioCompany = portfolioCompanyDao.save(portfolioCompany);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PortfolioCompanyDTO getPortfolioCompanyDTOById(Integer portfolioCompanyId) {
	
		PortfolioCompany portfolioCompany = portfolioCompanyDao.getById(portfolioCompanyId);
			
		
		PortfolioCompanyConvertCriteriaDTO convertCriteria = new PortfolioCompanyConvertCriteriaDTO();
		return(this.convertPortfolioCompanyToPortfolioCompanyDTO(portfolioCompany,convertCriteria));
	}







}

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
import com.northstarcapital.dao.FundDAO;
import com.northstarcapital.domain.Fund;
import com.northstarcapital.dto.FundDTO;
import com.northstarcapital.dto.FundSearchDTO;
import com.northstarcapital.dto.FundPageDTO;
import com.northstarcapital.dto.FundConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.FundService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class FundServiceImpl extends GenericServiceImpl<Fund, Integer> implements FundService {

    private final static Logger logger = LoggerFactory.getLogger(FundServiceImpl.class);

	@Autowired
	FundDAO fundDao;

	


	@Override
	public GenericDAO<Fund, Integer> getDAO() {
		return (GenericDAO<Fund, Integer>) fundDao;
	}
	
	public List<Fund> findAll () {
		List<Fund> funds = fundDao.findAll();
		
		return funds;	
		
	}

	public ResultDTO addFund(FundDTO fundDTO, RequestDTO requestDTO) {

		Fund fund = new Fund();

		fund.setFundId(fundDTO.getFundId());


		fund.setName(fundDTO.getName());


		fund.setLaunchDate(fundDTO.getLaunchDate());


		fund.setSize(fundDTO.getSize());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		fund = fundDao.save(fund);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Fund> getAllFunds(Pageable pageable) {
		return fundDao.findAll(pageable);
	}

	public Page<Fund> getAllFunds(Specification<Fund> spec, Pageable pageable) {
		return fundDao.findAll(spec, pageable);
	}

	public ResponseEntity<FundPageDTO> getFunds(FundSearchDTO fundSearchDTO) {
	
			Integer fundId = fundSearchDTO.getFundId(); 
 			String name = fundSearchDTO.getName(); 
    			String sortBy = fundSearchDTO.getSortBy();
			String sortOrder = fundSearchDTO.getSortOrder();
			String searchQuery = fundSearchDTO.getSearchQuery();
			Integer page = fundSearchDTO.getPage();
			Integer size = fundSearchDTO.getSize();

	        Specification<Fund> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, fundId, "fundId"); 
			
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

		Page<Fund> funds = this.getAllFunds(spec, pageable);
		
		//System.out.println(String.valueOf(funds.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(funds.getTotalPages()));
		
		List<Fund> fundsList = funds.getContent();
		
		FundConvertCriteriaDTO convertCriteria = new FundConvertCriteriaDTO();
		List<FundDTO> fundDTOs = this.convertFundsToFundDTOs(fundsList,convertCriteria);
		
		FundPageDTO fundPageDTO = new FundPageDTO();
		fundPageDTO.setFunds(fundDTOs);
		fundPageDTO.setTotalElements(funds.getTotalElements());
		return ResponseEntity.ok(fundPageDTO);
	}

	public List<FundDTO> convertFundsToFundDTOs(List<Fund> funds, FundConvertCriteriaDTO convertCriteria) {
		
		List<FundDTO> fundDTOs = new ArrayList<FundDTO>();
		
		for (Fund fund : funds) {
			fundDTOs.add(convertFundToFundDTO(fund,convertCriteria));
		}
		
		return fundDTOs;

	}
	
	public FundDTO convertFundToFundDTO(Fund fund, FundConvertCriteriaDTO convertCriteria) {
		
		FundDTO fundDTO = new FundDTO();
		
		fundDTO.setFundId(fund.getFundId());

	
		fundDTO.setName(fund.getName());

	
		fundDTO.setLaunchDate(fund.getLaunchDate());

	
		fundDTO.setSize(fund.getSize());

	

		
		return fundDTO;
	}

	public ResultDTO updateFund(FundDTO fundDTO, RequestDTO requestDTO) {
		
		Fund fund = fundDao.getById(fundDTO.getFundId());

		fund.setFundId(ControllerUtils.setValue(fund.getFundId(), fundDTO.getFundId()));

		fund.setName(ControllerUtils.setValue(fund.getName(), fundDTO.getName()));

		fund.setLaunchDate(ControllerUtils.setValue(fund.getLaunchDate(), fundDTO.getLaunchDate()));

		fund.setSize(ControllerUtils.setValue(fund.getSize(), fundDTO.getSize()));



        fund = fundDao.save(fund);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public FundDTO getFundDTOById(Integer fundId) {
	
		Fund fund = fundDao.getById(fundId);
			
		
		FundConvertCriteriaDTO convertCriteria = new FundConvertCriteriaDTO();
		return(this.convertFundToFundDTO(fund,convertCriteria));
	}







}

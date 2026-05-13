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
import com.northstarcapital.dao.DividendDAO;
import com.northstarcapital.domain.Dividend;
import com.northstarcapital.dto.DividendDTO;
import com.northstarcapital.dto.DividendSearchDTO;
import com.northstarcapital.dto.DividendPageDTO;
import com.northstarcapital.dto.DividendConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.DividendService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class DividendServiceImpl extends GenericServiceImpl<Dividend, Integer> implements DividendService {

    private final static Logger logger = LoggerFactory.getLogger(DividendServiceImpl.class);

	@Autowired
	DividendDAO dividendDao;

	


	@Override
	public GenericDAO<Dividend, Integer> getDAO() {
		return (GenericDAO<Dividend, Integer>) dividendDao;
	}
	
	public List<Dividend> findAll () {
		List<Dividend> dividends = dividendDao.findAll();
		
		return dividends;	
		
	}

	public ResultDTO addDividend(DividendDTO dividendDTO, RequestDTO requestDTO) {

		Dividend dividend = new Dividend();

		dividend.setDividendId(dividendDTO.getDividendId());


		dividend.setDeclarationDate(dividendDTO.getDeclarationDate());


		dividend.setPayoutDate(dividendDTO.getPayoutDate());


		dividend.setAmountPerShare(dividendDTO.getAmountPerShare());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		dividend = dividendDao.save(dividend);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Dividend> getAllDividends(Pageable pageable) {
		return dividendDao.findAll(pageable);
	}

	public Page<Dividend> getAllDividends(Specification<Dividend> spec, Pageable pageable) {
		return dividendDao.findAll(spec, pageable);
	}

	public ResponseEntity<DividendPageDTO> getDividends(DividendSearchDTO dividendSearchDTO) {
	
			Integer dividendId = dividendSearchDTO.getDividendId(); 
      			String sortBy = dividendSearchDTO.getSortBy();
			String sortOrder = dividendSearchDTO.getSortOrder();
			String searchQuery = dividendSearchDTO.getSearchQuery();
			Integer page = dividendSearchDTO.getPage();
			Integer size = dividendSearchDTO.getSize();

	        Specification<Dividend> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, dividendId, "dividendId"); 
			
 			
 			
			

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

		Page<Dividend> dividends = this.getAllDividends(spec, pageable);
		
		//System.out.println(String.valueOf(dividends.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(dividends.getTotalPages()));
		
		List<Dividend> dividendsList = dividends.getContent();
		
		DividendConvertCriteriaDTO convertCriteria = new DividendConvertCriteriaDTO();
		List<DividendDTO> dividendDTOs = this.convertDividendsToDividendDTOs(dividendsList,convertCriteria);
		
		DividendPageDTO dividendPageDTO = new DividendPageDTO();
		dividendPageDTO.setDividends(dividendDTOs);
		dividendPageDTO.setTotalElements(dividends.getTotalElements());
		return ResponseEntity.ok(dividendPageDTO);
	}

	public List<DividendDTO> convertDividendsToDividendDTOs(List<Dividend> dividends, DividendConvertCriteriaDTO convertCriteria) {
		
		List<DividendDTO> dividendDTOs = new ArrayList<DividendDTO>();
		
		for (Dividend dividend : dividends) {
			dividendDTOs.add(convertDividendToDividendDTO(dividend,convertCriteria));
		}
		
		return dividendDTOs;

	}
	
	public DividendDTO convertDividendToDividendDTO(Dividend dividend, DividendConvertCriteriaDTO convertCriteria) {
		
		DividendDTO dividendDTO = new DividendDTO();
		
		dividendDTO.setDividendId(dividend.getDividendId());

	
		dividendDTO.setDeclarationDate(dividend.getDeclarationDate());

	
		dividendDTO.setPayoutDate(dividend.getPayoutDate());

	
		dividendDTO.setAmountPerShare(dividend.getAmountPerShare());

	

		
		return dividendDTO;
	}

	public ResultDTO updateDividend(DividendDTO dividendDTO, RequestDTO requestDTO) {
		
		Dividend dividend = dividendDao.getById(dividendDTO.getDividendId());

		dividend.setDividendId(ControllerUtils.setValue(dividend.getDividendId(), dividendDTO.getDividendId()));

		dividend.setDeclarationDate(ControllerUtils.setValue(dividend.getDeclarationDate(), dividendDTO.getDeclarationDate()));

		dividend.setPayoutDate(ControllerUtils.setValue(dividend.getPayoutDate(), dividendDTO.getPayoutDate()));

		dividend.setAmountPerShare(ControllerUtils.setValue(dividend.getAmountPerShare(), dividendDTO.getAmountPerShare()));



        dividend = dividendDao.save(dividend);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public DividendDTO getDividendDTOById(Integer dividendId) {
	
		Dividend dividend = dividendDao.getById(dividendId);
			
		
		DividendConvertCriteriaDTO convertCriteria = new DividendConvertCriteriaDTO();
		return(this.convertDividendToDividendDTO(dividend,convertCriteria));
	}







}

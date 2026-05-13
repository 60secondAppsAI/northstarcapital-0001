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
import com.northstarcapital.dao.InvestmentDAO;
import com.northstarcapital.domain.Investment;
import com.northstarcapital.dto.InvestmentDTO;
import com.northstarcapital.dto.InvestmentSearchDTO;
import com.northstarcapital.dto.InvestmentPageDTO;
import com.northstarcapital.dto.InvestmentConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.InvestmentService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class InvestmentServiceImpl extends GenericServiceImpl<Investment, Integer> implements InvestmentService {

    private final static Logger logger = LoggerFactory.getLogger(InvestmentServiceImpl.class);

	@Autowired
	InvestmentDAO investmentDao;

	


	@Override
	public GenericDAO<Investment, Integer> getDAO() {
		return (GenericDAO<Investment, Integer>) investmentDao;
	}
	
	public List<Investment> findAll () {
		List<Investment> investments = investmentDao.findAll();
		
		return investments;	
		
	}

	public ResultDTO addInvestment(InvestmentDTO investmentDTO, RequestDTO requestDTO) {

		Investment investment = new Investment();

		investment.setInvestmentId(investmentDTO.getInvestmentId());


		investment.setAmount(investmentDTO.getAmount());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		investment = investmentDao.save(investment);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Investment> getAllInvestments(Pageable pageable) {
		return investmentDao.findAll(pageable);
	}

	public Page<Investment> getAllInvestments(Specification<Investment> spec, Pageable pageable) {
		return investmentDao.findAll(spec, pageable);
	}

	public ResponseEntity<InvestmentPageDTO> getInvestments(InvestmentSearchDTO investmentSearchDTO) {
	
			Integer investmentId = investmentSearchDTO.getInvestmentId(); 
  			String sortBy = investmentSearchDTO.getSortBy();
			String sortOrder = investmentSearchDTO.getSortOrder();
			String searchQuery = investmentSearchDTO.getSearchQuery();
			Integer page = investmentSearchDTO.getPage();
			Integer size = investmentSearchDTO.getSize();

	        Specification<Investment> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, investmentId, "investmentId"); 
			
			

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

		Page<Investment> investments = this.getAllInvestments(spec, pageable);
		
		//System.out.println(String.valueOf(investments.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(investments.getTotalPages()));
		
		List<Investment> investmentsList = investments.getContent();
		
		InvestmentConvertCriteriaDTO convertCriteria = new InvestmentConvertCriteriaDTO();
		List<InvestmentDTO> investmentDTOs = this.convertInvestmentsToInvestmentDTOs(investmentsList,convertCriteria);
		
		InvestmentPageDTO investmentPageDTO = new InvestmentPageDTO();
		investmentPageDTO.setInvestments(investmentDTOs);
		investmentPageDTO.setTotalElements(investments.getTotalElements());
		return ResponseEntity.ok(investmentPageDTO);
	}

	public List<InvestmentDTO> convertInvestmentsToInvestmentDTOs(List<Investment> investments, InvestmentConvertCriteriaDTO convertCriteria) {
		
		List<InvestmentDTO> investmentDTOs = new ArrayList<InvestmentDTO>();
		
		for (Investment investment : investments) {
			investmentDTOs.add(convertInvestmentToInvestmentDTO(investment,convertCriteria));
		}
		
		return investmentDTOs;

	}
	
	public InvestmentDTO convertInvestmentToInvestmentDTO(Investment investment, InvestmentConvertCriteriaDTO convertCriteria) {
		
		InvestmentDTO investmentDTO = new InvestmentDTO();
		
		investmentDTO.setInvestmentId(investment.getInvestmentId());

	
		investmentDTO.setAmount(investment.getAmount());

	

		
		return investmentDTO;
	}

	public ResultDTO updateInvestment(InvestmentDTO investmentDTO, RequestDTO requestDTO) {
		
		Investment investment = investmentDao.getById(investmentDTO.getInvestmentId());

		investment.setInvestmentId(ControllerUtils.setValue(investment.getInvestmentId(), investmentDTO.getInvestmentId()));

		investment.setAmount(ControllerUtils.setValue(investment.getAmount(), investmentDTO.getAmount()));



        investment = investmentDao.save(investment);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public InvestmentDTO getInvestmentDTOById(Integer investmentId) {
	
		Investment investment = investmentDao.getById(investmentId);
			
		
		InvestmentConvertCriteriaDTO convertCriteria = new InvestmentConvertCriteriaDTO();
		return(this.convertInvestmentToInvestmentDTO(investment,convertCriteria));
	}







}

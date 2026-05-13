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
import com.northstarcapital.dao.StrategyDAO;
import com.northstarcapital.domain.Strategy;
import com.northstarcapital.dto.StrategyDTO;
import com.northstarcapital.dto.StrategySearchDTO;
import com.northstarcapital.dto.StrategyPageDTO;
import com.northstarcapital.dto.StrategyConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.StrategyService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class StrategyServiceImpl extends GenericServiceImpl<Strategy, Integer> implements StrategyService {

    private final static Logger logger = LoggerFactory.getLogger(StrategyServiceImpl.class);

	@Autowired
	StrategyDAO strategyDao;

	


	@Override
	public GenericDAO<Strategy, Integer> getDAO() {
		return (GenericDAO<Strategy, Integer>) strategyDao;
	}
	
	public List<Strategy> findAll () {
		List<Strategy> strategys = strategyDao.findAll();
		
		return strategys;	
		
	}

	public ResultDTO addStrategy(StrategyDTO strategyDTO, RequestDTO requestDTO) {

		Strategy strategy = new Strategy();

		strategy.setStrategyId(strategyDTO.getStrategyId());


		strategy.setDescription(strategyDTO.getDescription());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		strategy = strategyDao.save(strategy);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Strategy> getAllStrategys(Pageable pageable) {
		return strategyDao.findAll(pageable);
	}

	public Page<Strategy> getAllStrategys(Specification<Strategy> spec, Pageable pageable) {
		return strategyDao.findAll(spec, pageable);
	}

	public ResponseEntity<StrategyPageDTO> getStrategys(StrategySearchDTO strategySearchDTO) {
	
			Integer strategyId = strategySearchDTO.getStrategyId(); 
 			String description = strategySearchDTO.getDescription(); 
 			String sortBy = strategySearchDTO.getSortBy();
			String sortOrder = strategySearchDTO.getSortOrder();
			String searchQuery = strategySearchDTO.getSearchQuery();
			Integer page = strategySearchDTO.getPage();
			Integer size = strategySearchDTO.getSize();

	        Specification<Strategy> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, strategyId, "strategyId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Strategy> strategys = this.getAllStrategys(spec, pageable);
		
		//System.out.println(String.valueOf(strategys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(strategys.getTotalPages()));
		
		List<Strategy> strategysList = strategys.getContent();
		
		StrategyConvertCriteriaDTO convertCriteria = new StrategyConvertCriteriaDTO();
		List<StrategyDTO> strategyDTOs = this.convertStrategysToStrategyDTOs(strategysList,convertCriteria);
		
		StrategyPageDTO strategyPageDTO = new StrategyPageDTO();
		strategyPageDTO.setStrategys(strategyDTOs);
		strategyPageDTO.setTotalElements(strategys.getTotalElements());
		return ResponseEntity.ok(strategyPageDTO);
	}

	public List<StrategyDTO> convertStrategysToStrategyDTOs(List<Strategy> strategys, StrategyConvertCriteriaDTO convertCriteria) {
		
		List<StrategyDTO> strategyDTOs = new ArrayList<StrategyDTO>();
		
		for (Strategy strategy : strategys) {
			strategyDTOs.add(convertStrategyToStrategyDTO(strategy,convertCriteria));
		}
		
		return strategyDTOs;

	}
	
	public StrategyDTO convertStrategyToStrategyDTO(Strategy strategy, StrategyConvertCriteriaDTO convertCriteria) {
		
		StrategyDTO strategyDTO = new StrategyDTO();
		
		strategyDTO.setStrategyId(strategy.getStrategyId());

	
		strategyDTO.setDescription(strategy.getDescription());

	

		
		return strategyDTO;
	}

	public ResultDTO updateStrategy(StrategyDTO strategyDTO, RequestDTO requestDTO) {
		
		Strategy strategy = strategyDao.getById(strategyDTO.getStrategyId());

		strategy.setStrategyId(ControllerUtils.setValue(strategy.getStrategyId(), strategyDTO.getStrategyId()));

		strategy.setDescription(ControllerUtils.setValue(strategy.getDescription(), strategyDTO.getDescription()));



        strategy = strategyDao.save(strategy);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public StrategyDTO getStrategyDTOById(Integer strategyId) {
	
		Strategy strategy = strategyDao.getById(strategyId);
			
		
		StrategyConvertCriteriaDTO convertCriteria = new StrategyConvertCriteriaDTO();
		return(this.convertStrategyToStrategyDTO(strategy,convertCriteria));
	}







}

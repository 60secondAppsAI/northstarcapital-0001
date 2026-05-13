package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.Strategy;
import com.northstarcapital.dto.StrategyDTO;
import com.northstarcapital.dto.StrategySearchDTO;
import com.northstarcapital.dto.StrategyPageDTO;
import com.northstarcapital.dto.StrategyConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface StrategyService extends GenericService<Strategy, Integer> {

	List<Strategy> findAll();

	ResultDTO addStrategy(StrategyDTO strategyDTO, RequestDTO requestDTO);

	ResultDTO updateStrategy(StrategyDTO strategyDTO, RequestDTO requestDTO);

    Page<Strategy> getAllStrategys(Pageable pageable);

    Page<Strategy> getAllStrategys(Specification<Strategy> spec, Pageable pageable);

	ResponseEntity<StrategyPageDTO> getStrategys(StrategySearchDTO strategySearchDTO);
	
	List<StrategyDTO> convertStrategysToStrategyDTOs(List<Strategy> strategys, StrategyConvertCriteriaDTO convertCriteria);

	StrategyDTO getStrategyDTOById(Integer strategyId);







}






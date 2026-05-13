package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.PerformanceMetric;
import com.northstarcapital.dto.PerformanceMetricDTO;
import com.northstarcapital.dto.PerformanceMetricSearchDTO;
import com.northstarcapital.dto.PerformanceMetricPageDTO;
import com.northstarcapital.dto.PerformanceMetricConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PerformanceMetricService extends GenericService<PerformanceMetric, Integer> {

	List<PerformanceMetric> findAll();

	ResultDTO addPerformanceMetric(PerformanceMetricDTO performanceMetricDTO, RequestDTO requestDTO);

	ResultDTO updatePerformanceMetric(PerformanceMetricDTO performanceMetricDTO, RequestDTO requestDTO);

    Page<PerformanceMetric> getAllPerformanceMetrics(Pageable pageable);

    Page<PerformanceMetric> getAllPerformanceMetrics(Specification<PerformanceMetric> spec, Pageable pageable);

	ResponseEntity<PerformanceMetricPageDTO> getPerformanceMetrics(PerformanceMetricSearchDTO performanceMetricSearchDTO);
	
	List<PerformanceMetricDTO> convertPerformanceMetricsToPerformanceMetricDTOs(List<PerformanceMetric> performanceMetrics, PerformanceMetricConvertCriteriaDTO convertCriteria);

	PerformanceMetricDTO getPerformanceMetricDTOById(Integer performanceMetricId);







}






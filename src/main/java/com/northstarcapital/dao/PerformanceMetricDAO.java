package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.PerformanceMetric;





public interface PerformanceMetricDAO extends GenericDAO<PerformanceMetric, Integer> {
  
	List<PerformanceMetric> findAll();
	






}



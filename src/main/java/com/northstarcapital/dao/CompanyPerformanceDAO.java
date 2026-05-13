package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.CompanyPerformance;





public interface CompanyPerformanceDAO extends GenericDAO<CompanyPerformance, Integer> {
  
	List<CompanyPerformance> findAll();
	






}



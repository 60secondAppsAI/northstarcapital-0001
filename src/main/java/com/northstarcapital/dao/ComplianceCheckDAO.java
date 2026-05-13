package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.ComplianceCheck;





public interface ComplianceCheckDAO extends GenericDAO<ComplianceCheck, Integer> {
  
	List<ComplianceCheck> findAll();
	






}



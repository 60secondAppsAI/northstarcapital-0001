package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.Auditor;





public interface AuditorDAO extends GenericDAO<Auditor, Integer> {
  
	List<Auditor> findAll();
	






}



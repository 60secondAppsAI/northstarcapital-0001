package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.DueDiligence;





public interface DueDiligenceDAO extends GenericDAO<DueDiligence, Integer> {
  
	List<DueDiligence> findAll();
	






}



package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.Advisor;





public interface AdvisorDAO extends GenericDAO<Advisor, Integer> {
  
	List<Advisor> findAll();
	






}



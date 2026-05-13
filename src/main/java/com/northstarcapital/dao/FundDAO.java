package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.Fund;





public interface FundDAO extends GenericDAO<Fund, Integer> {
  
	List<Fund> findAll();
	






}



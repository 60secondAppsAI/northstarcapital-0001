package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.FundManager;





public interface FundManagerDAO extends GenericDAO<FundManager, Integer> {
  
	List<FundManager> findAll();
	






}



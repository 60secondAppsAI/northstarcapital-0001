package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.Investment;





public interface InvestmentDAO extends GenericDAO<Investment, Integer> {
  
	List<Investment> findAll();
	






}



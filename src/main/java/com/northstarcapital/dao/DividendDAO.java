package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.Dividend;





public interface DividendDAO extends GenericDAO<Dividend, Integer> {
  
	List<Dividend> findAll();
	






}



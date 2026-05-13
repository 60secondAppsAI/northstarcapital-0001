package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.Strategy;





public interface StrategyDAO extends GenericDAO<Strategy, Integer> {
  
	List<Strategy> findAll();
	






}



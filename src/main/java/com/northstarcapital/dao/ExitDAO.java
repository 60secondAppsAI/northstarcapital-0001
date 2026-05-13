package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.Exit;





public interface ExitDAO extends GenericDAO<Exit, Integer> {
  
	List<Exit> findAll();
	






}



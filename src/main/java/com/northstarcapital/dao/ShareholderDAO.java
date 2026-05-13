package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.Shareholder;





public interface ShareholderDAO extends GenericDAO<Shareholder, Integer> {
  
	List<Shareholder> findAll();
	






}



package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.EquityFirm;





public interface EquityFirmDAO extends GenericDAO<EquityFirm, Integer> {
  
	List<EquityFirm> findAll();
	






}



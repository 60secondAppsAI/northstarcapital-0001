package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.LegalEntity;





public interface LegalEntityDAO extends GenericDAO<LegalEntity, Integer> {
  
	List<LegalEntity> findAll();
	






}



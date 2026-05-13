package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.AdvisoryBoard;





public interface AdvisoryBoardDAO extends GenericDAO<AdvisoryBoard, Integer> {
  
	List<AdvisoryBoard> findAll();
	






}



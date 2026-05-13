package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.Manager;





public interface ManagerDAO extends GenericDAO<Manager, Integer> {
  
	List<Manager> findAll();
	






}



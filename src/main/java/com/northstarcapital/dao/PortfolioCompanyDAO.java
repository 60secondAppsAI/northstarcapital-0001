package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.PortfolioCompany;





public interface PortfolioCompanyDAO extends GenericDAO<PortfolioCompany, Integer> {
  
	List<PortfolioCompany> findAll();
	






}



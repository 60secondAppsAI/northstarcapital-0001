package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.Meeting;





public interface MeetingDAO extends GenericDAO<Meeting, Integer> {
  
	List<Meeting> findAll();
	






}



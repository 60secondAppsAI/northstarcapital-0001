package com.northstarcapital.dao;

import java.util.List;

import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.domain.BoardMember;





public interface BoardMemberDAO extends GenericDAO<BoardMember, Integer> {
  
	List<BoardMember> findAll();
	






}



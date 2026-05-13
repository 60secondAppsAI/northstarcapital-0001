package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.BoardMember;
import com.northstarcapital.dto.BoardMemberDTO;
import com.northstarcapital.dto.BoardMemberSearchDTO;
import com.northstarcapital.dto.BoardMemberPageDTO;
import com.northstarcapital.dto.BoardMemberConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BoardMemberService extends GenericService<BoardMember, Integer> {

	List<BoardMember> findAll();

	ResultDTO addBoardMember(BoardMemberDTO boardMemberDTO, RequestDTO requestDTO);

	ResultDTO updateBoardMember(BoardMemberDTO boardMemberDTO, RequestDTO requestDTO);

    Page<BoardMember> getAllBoardMembers(Pageable pageable);

    Page<BoardMember> getAllBoardMembers(Specification<BoardMember> spec, Pageable pageable);

	ResponseEntity<BoardMemberPageDTO> getBoardMembers(BoardMemberSearchDTO boardMemberSearchDTO);
	
	List<BoardMemberDTO> convertBoardMembersToBoardMemberDTOs(List<BoardMember> boardMembers, BoardMemberConvertCriteriaDTO convertCriteria);

	BoardMemberDTO getBoardMemberDTOById(Integer boardMemberId);







}






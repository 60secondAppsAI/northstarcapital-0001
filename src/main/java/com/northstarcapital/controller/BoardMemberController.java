package com.northstarcapital.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.northstarcapital.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.northstarcapital.domain.BoardMember;
import com.northstarcapital.dto.BoardMemberDTO;
import com.northstarcapital.dto.BoardMemberSearchDTO;
import com.northstarcapital.dto.BoardMemberPageDTO;
import com.northstarcapital.service.BoardMemberService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/boardMember")
@RestController
public class BoardMemberController {

	private final static Logger logger = LoggerFactory.getLogger(BoardMemberController.class);

	@Autowired
	BoardMemberService boardMemberService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<BoardMember> getAll() {

		List<BoardMember> boardMembers = boardMemberService.findAll();
		
		return boardMembers;	
	}

	@GetMapping(value = "/{boardMemberId}")
	@ResponseBody
	public BoardMemberDTO getBoardMember(@PathVariable Integer boardMemberId) {
		
		return (boardMemberService.getBoardMemberDTOById(boardMemberId));
	}

 	@RequestMapping(value = "/addBoardMember", method = RequestMethod.POST)
	public ResponseEntity<?> addBoardMember(@RequestBody BoardMemberDTO boardMemberDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = boardMemberService.addBoardMember(boardMemberDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/boardMembers")
	public ResponseEntity<BoardMemberPageDTO> getBoardMembers(BoardMemberSearchDTO boardMemberSearchDTO) {
 
		return boardMemberService.getBoardMembers(boardMemberSearchDTO);
	}	

	@RequestMapping(value = "/updateBoardMember", method = RequestMethod.POST)
	public ResponseEntity<?> updateBoardMember(@RequestBody BoardMemberDTO boardMemberDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = boardMemberService.updateBoardMember(boardMemberDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

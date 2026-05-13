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

import com.northstarcapital.domain.AdvisoryBoard;
import com.northstarcapital.dto.AdvisoryBoardDTO;
import com.northstarcapital.dto.AdvisoryBoardSearchDTO;
import com.northstarcapital.dto.AdvisoryBoardPageDTO;
import com.northstarcapital.service.AdvisoryBoardService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/advisoryBoard")
@RestController
public class AdvisoryBoardController {

	private final static Logger logger = LoggerFactory.getLogger(AdvisoryBoardController.class);

	@Autowired
	AdvisoryBoardService advisoryBoardService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<AdvisoryBoard> getAll() {

		List<AdvisoryBoard> advisoryBoards = advisoryBoardService.findAll();
		
		return advisoryBoards;	
	}

	@GetMapping(value = "/{advisoryBoardId}")
	@ResponseBody
	public AdvisoryBoardDTO getAdvisoryBoard(@PathVariable Integer advisoryBoardId) {
		
		return (advisoryBoardService.getAdvisoryBoardDTOById(advisoryBoardId));
	}

 	@RequestMapping(value = "/addAdvisoryBoard", method = RequestMethod.POST)
	public ResponseEntity<?> addAdvisoryBoard(@RequestBody AdvisoryBoardDTO advisoryBoardDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = advisoryBoardService.addAdvisoryBoard(advisoryBoardDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/advisoryBoards")
	public ResponseEntity<AdvisoryBoardPageDTO> getAdvisoryBoards(AdvisoryBoardSearchDTO advisoryBoardSearchDTO) {
 
		return advisoryBoardService.getAdvisoryBoards(advisoryBoardSearchDTO);
	}	

	@RequestMapping(value = "/updateAdvisoryBoard", method = RequestMethod.POST)
	public ResponseEntity<?> updateAdvisoryBoard(@RequestBody AdvisoryBoardDTO advisoryBoardDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = advisoryBoardService.updateAdvisoryBoard(advisoryBoardDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

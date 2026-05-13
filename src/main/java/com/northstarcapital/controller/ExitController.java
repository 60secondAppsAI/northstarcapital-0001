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

import com.northstarcapital.domain.Exit;
import com.northstarcapital.dto.ExitDTO;
import com.northstarcapital.dto.ExitSearchDTO;
import com.northstarcapital.dto.ExitPageDTO;
import com.northstarcapital.service.ExitService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/exit")
@RestController
public class ExitController {

	private final static Logger logger = LoggerFactory.getLogger(ExitController.class);

	@Autowired
	ExitService exitService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Exit> getAll() {

		List<Exit> exits = exitService.findAll();
		
		return exits;	
	}

	@GetMapping(value = "/{exitId}")
	@ResponseBody
	public ExitDTO getExit(@PathVariable Integer exitId) {
		
		return (exitService.getExitDTOById(exitId));
	}

 	@RequestMapping(value = "/addExit", method = RequestMethod.POST)
	public ResponseEntity<?> addExit(@RequestBody ExitDTO exitDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = exitService.addExit(exitDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/exits")
	public ResponseEntity<ExitPageDTO> getExits(ExitSearchDTO exitSearchDTO) {
 
		return exitService.getExits(exitSearchDTO);
	}	

	@RequestMapping(value = "/updateExit", method = RequestMethod.POST)
	public ResponseEntity<?> updateExit(@RequestBody ExitDTO exitDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = exitService.updateExit(exitDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

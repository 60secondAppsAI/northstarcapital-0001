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

import com.northstarcapital.domain.DueDiligence;
import com.northstarcapital.dto.DueDiligenceDTO;
import com.northstarcapital.dto.DueDiligenceSearchDTO;
import com.northstarcapital.dto.DueDiligencePageDTO;
import com.northstarcapital.service.DueDiligenceService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/dueDiligence")
@RestController
public class DueDiligenceController {

	private final static Logger logger = LoggerFactory.getLogger(DueDiligenceController.class);

	@Autowired
	DueDiligenceService dueDiligenceService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<DueDiligence> getAll() {

		List<DueDiligence> dueDiligences = dueDiligenceService.findAll();
		
		return dueDiligences;	
	}

	@GetMapping(value = "/{dueDiligenceId}")
	@ResponseBody
	public DueDiligenceDTO getDueDiligence(@PathVariable Integer dueDiligenceId) {
		
		return (dueDiligenceService.getDueDiligenceDTOById(dueDiligenceId));
	}

 	@RequestMapping(value = "/addDueDiligence", method = RequestMethod.POST)
	public ResponseEntity<?> addDueDiligence(@RequestBody DueDiligenceDTO dueDiligenceDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = dueDiligenceService.addDueDiligence(dueDiligenceDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/dueDiligences")
	public ResponseEntity<DueDiligencePageDTO> getDueDiligences(DueDiligenceSearchDTO dueDiligenceSearchDTO) {
 
		return dueDiligenceService.getDueDiligences(dueDiligenceSearchDTO);
	}	

	@RequestMapping(value = "/updateDueDiligence", method = RequestMethod.POST)
	public ResponseEntity<?> updateDueDiligence(@RequestBody DueDiligenceDTO dueDiligenceDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = dueDiligenceService.updateDueDiligence(dueDiligenceDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

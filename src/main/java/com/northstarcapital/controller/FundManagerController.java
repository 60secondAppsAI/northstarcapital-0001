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

import com.northstarcapital.domain.FundManager;
import com.northstarcapital.dto.FundManagerDTO;
import com.northstarcapital.dto.FundManagerSearchDTO;
import com.northstarcapital.dto.FundManagerPageDTO;
import com.northstarcapital.service.FundManagerService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/fundManager")
@RestController
public class FundManagerController {

	private final static Logger logger = LoggerFactory.getLogger(FundManagerController.class);

	@Autowired
	FundManagerService fundManagerService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<FundManager> getAll() {

		List<FundManager> fundManagers = fundManagerService.findAll();
		
		return fundManagers;	
	}

	@GetMapping(value = "/{fundManagerId}")
	@ResponseBody
	public FundManagerDTO getFundManager(@PathVariable Integer fundManagerId) {
		
		return (fundManagerService.getFundManagerDTOById(fundManagerId));
	}

 	@RequestMapping(value = "/addFundManager", method = RequestMethod.POST)
	public ResponseEntity<?> addFundManager(@RequestBody FundManagerDTO fundManagerDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = fundManagerService.addFundManager(fundManagerDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/fundManagers")
	public ResponseEntity<FundManagerPageDTO> getFundManagers(FundManagerSearchDTO fundManagerSearchDTO) {
 
		return fundManagerService.getFundManagers(fundManagerSearchDTO);
	}	

	@RequestMapping(value = "/updateFundManager", method = RequestMethod.POST)
	public ResponseEntity<?> updateFundManager(@RequestBody FundManagerDTO fundManagerDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = fundManagerService.updateFundManager(fundManagerDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

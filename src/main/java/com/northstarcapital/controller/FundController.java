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

import com.northstarcapital.domain.Fund;
import com.northstarcapital.dto.FundDTO;
import com.northstarcapital.dto.FundSearchDTO;
import com.northstarcapital.dto.FundPageDTO;
import com.northstarcapital.service.FundService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/fund")
@RestController
public class FundController {

	private final static Logger logger = LoggerFactory.getLogger(FundController.class);

	@Autowired
	FundService fundService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Fund> getAll() {

		List<Fund> funds = fundService.findAll();
		
		return funds;	
	}

	@GetMapping(value = "/{fundId}")
	@ResponseBody
	public FundDTO getFund(@PathVariable Integer fundId) {
		
		return (fundService.getFundDTOById(fundId));
	}

 	@RequestMapping(value = "/addFund", method = RequestMethod.POST)
	public ResponseEntity<?> addFund(@RequestBody FundDTO fundDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = fundService.addFund(fundDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/funds")
	public ResponseEntity<FundPageDTO> getFunds(FundSearchDTO fundSearchDTO) {
 
		return fundService.getFunds(fundSearchDTO);
	}	

	@RequestMapping(value = "/updateFund", method = RequestMethod.POST)
	public ResponseEntity<?> updateFund(@RequestBody FundDTO fundDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = fundService.updateFund(fundDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

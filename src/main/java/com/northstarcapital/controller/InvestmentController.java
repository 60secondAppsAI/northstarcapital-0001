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

import com.northstarcapital.domain.Investment;
import com.northstarcapital.dto.InvestmentDTO;
import com.northstarcapital.dto.InvestmentSearchDTO;
import com.northstarcapital.dto.InvestmentPageDTO;
import com.northstarcapital.service.InvestmentService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/investment")
@RestController
public class InvestmentController {

	private final static Logger logger = LoggerFactory.getLogger(InvestmentController.class);

	@Autowired
	InvestmentService investmentService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Investment> getAll() {

		List<Investment> investments = investmentService.findAll();
		
		return investments;	
	}

	@GetMapping(value = "/{investmentId}")
	@ResponseBody
	public InvestmentDTO getInvestment(@PathVariable Integer investmentId) {
		
		return (investmentService.getInvestmentDTOById(investmentId));
	}

 	@RequestMapping(value = "/addInvestment", method = RequestMethod.POST)
	public ResponseEntity<?> addInvestment(@RequestBody InvestmentDTO investmentDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = investmentService.addInvestment(investmentDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/investments")
	public ResponseEntity<InvestmentPageDTO> getInvestments(InvestmentSearchDTO investmentSearchDTO) {
 
		return investmentService.getInvestments(investmentSearchDTO);
	}	

	@RequestMapping(value = "/updateInvestment", method = RequestMethod.POST)
	public ResponseEntity<?> updateInvestment(@RequestBody InvestmentDTO investmentDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = investmentService.updateInvestment(investmentDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

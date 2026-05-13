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

import com.northstarcapital.domain.CompanyPerformance;
import com.northstarcapital.dto.CompanyPerformanceDTO;
import com.northstarcapital.dto.CompanyPerformanceSearchDTO;
import com.northstarcapital.dto.CompanyPerformancePageDTO;
import com.northstarcapital.service.CompanyPerformanceService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/companyPerformance")
@RestController
public class CompanyPerformanceController {

	private final static Logger logger = LoggerFactory.getLogger(CompanyPerformanceController.class);

	@Autowired
	CompanyPerformanceService companyPerformanceService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<CompanyPerformance> getAll() {

		List<CompanyPerformance> companyPerformances = companyPerformanceService.findAll();
		
		return companyPerformances;	
	}

	@GetMapping(value = "/{companyPerformanceId}")
	@ResponseBody
	public CompanyPerformanceDTO getCompanyPerformance(@PathVariable Integer companyPerformanceId) {
		
		return (companyPerformanceService.getCompanyPerformanceDTOById(companyPerformanceId));
	}

 	@RequestMapping(value = "/addCompanyPerformance", method = RequestMethod.POST)
	public ResponseEntity<?> addCompanyPerformance(@RequestBody CompanyPerformanceDTO companyPerformanceDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = companyPerformanceService.addCompanyPerformance(companyPerformanceDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/companyPerformances")
	public ResponseEntity<CompanyPerformancePageDTO> getCompanyPerformances(CompanyPerformanceSearchDTO companyPerformanceSearchDTO) {
 
		return companyPerformanceService.getCompanyPerformances(companyPerformanceSearchDTO);
	}	

	@RequestMapping(value = "/updateCompanyPerformance", method = RequestMethod.POST)
	public ResponseEntity<?> updateCompanyPerformance(@RequestBody CompanyPerformanceDTO companyPerformanceDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = companyPerformanceService.updateCompanyPerformance(companyPerformanceDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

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

import com.northstarcapital.domain.PortfolioCompany;
import com.northstarcapital.dto.PortfolioCompanyDTO;
import com.northstarcapital.dto.PortfolioCompanySearchDTO;
import com.northstarcapital.dto.PortfolioCompanyPageDTO;
import com.northstarcapital.service.PortfolioCompanyService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/portfolioCompany")
@RestController
public class PortfolioCompanyController {

	private final static Logger logger = LoggerFactory.getLogger(PortfolioCompanyController.class);

	@Autowired
	PortfolioCompanyService portfolioCompanyService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<PortfolioCompany> getAll() {

		List<PortfolioCompany> portfolioCompanys = portfolioCompanyService.findAll();
		
		return portfolioCompanys;	
	}

	@GetMapping(value = "/{portfolioCompanyId}")
	@ResponseBody
	public PortfolioCompanyDTO getPortfolioCompany(@PathVariable Integer portfolioCompanyId) {
		
		return (portfolioCompanyService.getPortfolioCompanyDTOById(portfolioCompanyId));
	}

 	@RequestMapping(value = "/addPortfolioCompany", method = RequestMethod.POST)
	public ResponseEntity<?> addPortfolioCompany(@RequestBody PortfolioCompanyDTO portfolioCompanyDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = portfolioCompanyService.addPortfolioCompany(portfolioCompanyDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/portfolioCompanys")
	public ResponseEntity<PortfolioCompanyPageDTO> getPortfolioCompanys(PortfolioCompanySearchDTO portfolioCompanySearchDTO) {
 
		return portfolioCompanyService.getPortfolioCompanys(portfolioCompanySearchDTO);
	}	

	@RequestMapping(value = "/updatePortfolioCompany", method = RequestMethod.POST)
	public ResponseEntity<?> updatePortfolioCompany(@RequestBody PortfolioCompanyDTO portfolioCompanyDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = portfolioCompanyService.updatePortfolioCompany(portfolioCompanyDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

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

import com.northstarcapital.domain.EquityFirm;
import com.northstarcapital.dto.EquityFirmDTO;
import com.northstarcapital.dto.EquityFirmSearchDTO;
import com.northstarcapital.dto.EquityFirmPageDTO;
import com.northstarcapital.service.EquityFirmService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/equityFirm")
@RestController
public class EquityFirmController {

	private final static Logger logger = LoggerFactory.getLogger(EquityFirmController.class);

	@Autowired
	EquityFirmService equityFirmService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<EquityFirm> getAll() {

		List<EquityFirm> equityFirms = equityFirmService.findAll();
		
		return equityFirms;	
	}

	@GetMapping(value = "/{equityFirmId}")
	@ResponseBody
	public EquityFirmDTO getEquityFirm(@PathVariable Integer equityFirmId) {
		
		return (equityFirmService.getEquityFirmDTOById(equityFirmId));
	}

 	@RequestMapping(value = "/addEquityFirm", method = RequestMethod.POST)
	public ResponseEntity<?> addEquityFirm(@RequestBody EquityFirmDTO equityFirmDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = equityFirmService.addEquityFirm(equityFirmDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/equityFirms")
	public ResponseEntity<EquityFirmPageDTO> getEquityFirms(EquityFirmSearchDTO equityFirmSearchDTO) {
 
		return equityFirmService.getEquityFirms(equityFirmSearchDTO);
	}	

	@RequestMapping(value = "/updateEquityFirm", method = RequestMethod.POST)
	public ResponseEntity<?> updateEquityFirm(@RequestBody EquityFirmDTO equityFirmDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = equityFirmService.updateEquityFirm(equityFirmDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

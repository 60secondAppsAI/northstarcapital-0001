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

import com.northstarcapital.domain.LegalEntity;
import com.northstarcapital.dto.LegalEntityDTO;
import com.northstarcapital.dto.LegalEntitySearchDTO;
import com.northstarcapital.dto.LegalEntityPageDTO;
import com.northstarcapital.service.LegalEntityService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/legalEntity")
@RestController
public class LegalEntityController {

	private final static Logger logger = LoggerFactory.getLogger(LegalEntityController.class);

	@Autowired
	LegalEntityService legalEntityService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<LegalEntity> getAll() {

		List<LegalEntity> legalEntitys = legalEntityService.findAll();
		
		return legalEntitys;	
	}

	@GetMapping(value = "/{legalEntityId}")
	@ResponseBody
	public LegalEntityDTO getLegalEntity(@PathVariable Integer legalEntityId) {
		
		return (legalEntityService.getLegalEntityDTOById(legalEntityId));
	}

 	@RequestMapping(value = "/addLegalEntity", method = RequestMethod.POST)
	public ResponseEntity<?> addLegalEntity(@RequestBody LegalEntityDTO legalEntityDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = legalEntityService.addLegalEntity(legalEntityDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/legalEntitys")
	public ResponseEntity<LegalEntityPageDTO> getLegalEntitys(LegalEntitySearchDTO legalEntitySearchDTO) {
 
		return legalEntityService.getLegalEntitys(legalEntitySearchDTO);
	}	

	@RequestMapping(value = "/updateLegalEntity", method = RequestMethod.POST)
	public ResponseEntity<?> updateLegalEntity(@RequestBody LegalEntityDTO legalEntityDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = legalEntityService.updateLegalEntity(legalEntityDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

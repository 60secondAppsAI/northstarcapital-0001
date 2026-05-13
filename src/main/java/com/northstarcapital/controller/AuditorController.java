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

import com.northstarcapital.domain.Auditor;
import com.northstarcapital.dto.AuditorDTO;
import com.northstarcapital.dto.AuditorSearchDTO;
import com.northstarcapital.dto.AuditorPageDTO;
import com.northstarcapital.service.AuditorService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/auditor")
@RestController
public class AuditorController {

	private final static Logger logger = LoggerFactory.getLogger(AuditorController.class);

	@Autowired
	AuditorService auditorService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Auditor> getAll() {

		List<Auditor> auditors = auditorService.findAll();
		
		return auditors;	
	}

	@GetMapping(value = "/{auditorId}")
	@ResponseBody
	public AuditorDTO getAuditor(@PathVariable Integer auditorId) {
		
		return (auditorService.getAuditorDTOById(auditorId));
	}

 	@RequestMapping(value = "/addAuditor", method = RequestMethod.POST)
	public ResponseEntity<?> addAuditor(@RequestBody AuditorDTO auditorDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = auditorService.addAuditor(auditorDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/auditors")
	public ResponseEntity<AuditorPageDTO> getAuditors(AuditorSearchDTO auditorSearchDTO) {
 
		return auditorService.getAuditors(auditorSearchDTO);
	}	

	@RequestMapping(value = "/updateAuditor", method = RequestMethod.POST)
	public ResponseEntity<?> updateAuditor(@RequestBody AuditorDTO auditorDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = auditorService.updateAuditor(auditorDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

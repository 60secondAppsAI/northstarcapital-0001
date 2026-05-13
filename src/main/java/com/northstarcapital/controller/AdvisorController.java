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

import com.northstarcapital.domain.Advisor;
import com.northstarcapital.dto.AdvisorDTO;
import com.northstarcapital.dto.AdvisorSearchDTO;
import com.northstarcapital.dto.AdvisorPageDTO;
import com.northstarcapital.service.AdvisorService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/advisor")
@RestController
public class AdvisorController {

	private final static Logger logger = LoggerFactory.getLogger(AdvisorController.class);

	@Autowired
	AdvisorService advisorService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Advisor> getAll() {

		List<Advisor> advisors = advisorService.findAll();
		
		return advisors;	
	}

	@GetMapping(value = "/{advisorId}")
	@ResponseBody
	public AdvisorDTO getAdvisor(@PathVariable Integer advisorId) {
		
		return (advisorService.getAdvisorDTOById(advisorId));
	}

 	@RequestMapping(value = "/addAdvisor", method = RequestMethod.POST)
	public ResponseEntity<?> addAdvisor(@RequestBody AdvisorDTO advisorDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = advisorService.addAdvisor(advisorDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/advisors")
	public ResponseEntity<AdvisorPageDTO> getAdvisors(AdvisorSearchDTO advisorSearchDTO) {
 
		return advisorService.getAdvisors(advisorSearchDTO);
	}	

	@RequestMapping(value = "/updateAdvisor", method = RequestMethod.POST)
	public ResponseEntity<?> updateAdvisor(@RequestBody AdvisorDTO advisorDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = advisorService.updateAdvisor(advisorDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

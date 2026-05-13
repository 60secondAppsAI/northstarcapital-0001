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

import com.northstarcapital.domain.Shareholder;
import com.northstarcapital.dto.ShareholderDTO;
import com.northstarcapital.dto.ShareholderSearchDTO;
import com.northstarcapital.dto.ShareholderPageDTO;
import com.northstarcapital.service.ShareholderService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/shareholder")
@RestController
public class ShareholderController {

	private final static Logger logger = LoggerFactory.getLogger(ShareholderController.class);

	@Autowired
	ShareholderService shareholderService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Shareholder> getAll() {

		List<Shareholder> shareholders = shareholderService.findAll();
		
		return shareholders;	
	}

	@GetMapping(value = "/{shareholderId}")
	@ResponseBody
	public ShareholderDTO getShareholder(@PathVariable Integer shareholderId) {
		
		return (shareholderService.getShareholderDTOById(shareholderId));
	}

 	@RequestMapping(value = "/addShareholder", method = RequestMethod.POST)
	public ResponseEntity<?> addShareholder(@RequestBody ShareholderDTO shareholderDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = shareholderService.addShareholder(shareholderDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/shareholders")
	public ResponseEntity<ShareholderPageDTO> getShareholders(ShareholderSearchDTO shareholderSearchDTO) {
 
		return shareholderService.getShareholders(shareholderSearchDTO);
	}	

	@RequestMapping(value = "/updateShareholder", method = RequestMethod.POST)
	public ResponseEntity<?> updateShareholder(@RequestBody ShareholderDTO shareholderDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = shareholderService.updateShareholder(shareholderDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

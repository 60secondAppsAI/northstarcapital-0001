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

import com.northstarcapital.domain.Manager;
import com.northstarcapital.dto.ManagerDTO;
import com.northstarcapital.dto.ManagerSearchDTO;
import com.northstarcapital.dto.ManagerPageDTO;
import com.northstarcapital.service.ManagerService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/manager")
@RestController
public class ManagerController {

	private final static Logger logger = LoggerFactory.getLogger(ManagerController.class);

	@Autowired
	ManagerService managerService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Manager> getAll() {

		List<Manager> managers = managerService.findAll();
		
		return managers;	
	}

	@GetMapping(value = "/{managerId}")
	@ResponseBody
	public ManagerDTO getManager(@PathVariable Integer managerId) {
		
		return (managerService.getManagerDTOById(managerId));
	}

 	@RequestMapping(value = "/addManager", method = RequestMethod.POST)
	public ResponseEntity<?> addManager(@RequestBody ManagerDTO managerDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = managerService.addManager(managerDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/managers")
	public ResponseEntity<ManagerPageDTO> getManagers(ManagerSearchDTO managerSearchDTO) {
 
		return managerService.getManagers(managerSearchDTO);
	}	

	@RequestMapping(value = "/updateManager", method = RequestMethod.POST)
	public ResponseEntity<?> updateManager(@RequestBody ManagerDTO managerDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = managerService.updateManager(managerDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

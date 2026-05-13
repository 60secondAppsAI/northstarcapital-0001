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

import com.northstarcapital.domain.Meeting;
import com.northstarcapital.dto.MeetingDTO;
import com.northstarcapital.dto.MeetingSearchDTO;
import com.northstarcapital.dto.MeetingPageDTO;
import com.northstarcapital.service.MeetingService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/meeting")
@RestController
public class MeetingController {

	private final static Logger logger = LoggerFactory.getLogger(MeetingController.class);

	@Autowired
	MeetingService meetingService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Meeting> getAll() {

		List<Meeting> meetings = meetingService.findAll();
		
		return meetings;	
	}

	@GetMapping(value = "/{meetingId}")
	@ResponseBody
	public MeetingDTO getMeeting(@PathVariable Integer meetingId) {
		
		return (meetingService.getMeetingDTOById(meetingId));
	}

 	@RequestMapping(value = "/addMeeting", method = RequestMethod.POST)
	public ResponseEntity<?> addMeeting(@RequestBody MeetingDTO meetingDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = meetingService.addMeeting(meetingDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/meetings")
	public ResponseEntity<MeetingPageDTO> getMeetings(MeetingSearchDTO meetingSearchDTO) {
 
		return meetingService.getMeetings(meetingSearchDTO);
	}	

	@RequestMapping(value = "/updateMeeting", method = RequestMethod.POST)
	public ResponseEntity<?> updateMeeting(@RequestBody MeetingDTO meetingDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = meetingService.updateMeeting(meetingDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

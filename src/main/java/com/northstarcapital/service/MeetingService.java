package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.Meeting;
import com.northstarcapital.dto.MeetingDTO;
import com.northstarcapital.dto.MeetingSearchDTO;
import com.northstarcapital.dto.MeetingPageDTO;
import com.northstarcapital.dto.MeetingConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface MeetingService extends GenericService<Meeting, Integer> {

	List<Meeting> findAll();

	ResultDTO addMeeting(MeetingDTO meetingDTO, RequestDTO requestDTO);

	ResultDTO updateMeeting(MeetingDTO meetingDTO, RequestDTO requestDTO);

    Page<Meeting> getAllMeetings(Pageable pageable);

    Page<Meeting> getAllMeetings(Specification<Meeting> spec, Pageable pageable);

	ResponseEntity<MeetingPageDTO> getMeetings(MeetingSearchDTO meetingSearchDTO);
	
	List<MeetingDTO> convertMeetingsToMeetingDTOs(List<Meeting> meetings, MeetingConvertCriteriaDTO convertCriteria);

	MeetingDTO getMeetingDTOById(Integer meetingId);







}






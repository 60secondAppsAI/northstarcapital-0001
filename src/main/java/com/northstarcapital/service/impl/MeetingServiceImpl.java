package com.northstarcapital.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.northstarcapital.dao.GenericDAO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.service.impl.GenericServiceImpl;
import com.northstarcapital.dao.MeetingDAO;
import com.northstarcapital.domain.Meeting;
import com.northstarcapital.dto.MeetingDTO;
import com.northstarcapital.dto.MeetingSearchDTO;
import com.northstarcapital.dto.MeetingPageDTO;
import com.northstarcapital.dto.MeetingConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.MeetingService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class MeetingServiceImpl extends GenericServiceImpl<Meeting, Integer> implements MeetingService {

    private final static Logger logger = LoggerFactory.getLogger(MeetingServiceImpl.class);

	@Autowired
	MeetingDAO meetingDao;

	


	@Override
	public GenericDAO<Meeting, Integer> getDAO() {
		return (GenericDAO<Meeting, Integer>) meetingDao;
	}
	
	public List<Meeting> findAll () {
		List<Meeting> meetings = meetingDao.findAll();
		
		return meetings;	
		
	}

	public ResultDTO addMeeting(MeetingDTO meetingDTO, RequestDTO requestDTO) {

		Meeting meeting = new Meeting();

		meeting.setMeetingId(meetingDTO.getMeetingId());


		meeting.setDate(meetingDTO.getDate());


		meeting.setLocation(meetingDTO.getLocation());


		meeting.setAgenda(meetingDTO.getAgenda());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		meeting = meetingDao.save(meeting);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Meeting> getAllMeetings(Pageable pageable) {
		return meetingDao.findAll(pageable);
	}

	public Page<Meeting> getAllMeetings(Specification<Meeting> spec, Pageable pageable) {
		return meetingDao.findAll(spec, pageable);
	}

	public ResponseEntity<MeetingPageDTO> getMeetings(MeetingSearchDTO meetingSearchDTO) {
	
			Integer meetingId = meetingSearchDTO.getMeetingId(); 
   			String location = meetingSearchDTO.getLocation(); 
 			String agenda = meetingSearchDTO.getAgenda(); 
 			String sortBy = meetingSearchDTO.getSortBy();
			String sortOrder = meetingSearchDTO.getSortOrder();
			String searchQuery = meetingSearchDTO.getSearchQuery();
			Integer page = meetingSearchDTO.getPage();
			Integer size = meetingSearchDTO.getSize();

	        Specification<Meeting> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, meetingId, "meetingId"); 
			
 			
			spec = ControllerUtils.andIfNecessary(spec, location, "location"); 
			
			spec = ControllerUtils.andIfNecessary(spec, agenda, "agenda"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("location")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("agenda")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Meeting> meetings = this.getAllMeetings(spec, pageable);
		
		//System.out.println(String.valueOf(meetings.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(meetings.getTotalPages()));
		
		List<Meeting> meetingsList = meetings.getContent();
		
		MeetingConvertCriteriaDTO convertCriteria = new MeetingConvertCriteriaDTO();
		List<MeetingDTO> meetingDTOs = this.convertMeetingsToMeetingDTOs(meetingsList,convertCriteria);
		
		MeetingPageDTO meetingPageDTO = new MeetingPageDTO();
		meetingPageDTO.setMeetings(meetingDTOs);
		meetingPageDTO.setTotalElements(meetings.getTotalElements());
		return ResponseEntity.ok(meetingPageDTO);
	}

	public List<MeetingDTO> convertMeetingsToMeetingDTOs(List<Meeting> meetings, MeetingConvertCriteriaDTO convertCriteria) {
		
		List<MeetingDTO> meetingDTOs = new ArrayList<MeetingDTO>();
		
		for (Meeting meeting : meetings) {
			meetingDTOs.add(convertMeetingToMeetingDTO(meeting,convertCriteria));
		}
		
		return meetingDTOs;

	}
	
	public MeetingDTO convertMeetingToMeetingDTO(Meeting meeting, MeetingConvertCriteriaDTO convertCriteria) {
		
		MeetingDTO meetingDTO = new MeetingDTO();
		
		meetingDTO.setMeetingId(meeting.getMeetingId());

	
		meetingDTO.setDate(meeting.getDate());

	
		meetingDTO.setLocation(meeting.getLocation());

	
		meetingDTO.setAgenda(meeting.getAgenda());

	

		
		return meetingDTO;
	}

	public ResultDTO updateMeeting(MeetingDTO meetingDTO, RequestDTO requestDTO) {
		
		Meeting meeting = meetingDao.getById(meetingDTO.getMeetingId());

		meeting.setMeetingId(ControllerUtils.setValue(meeting.getMeetingId(), meetingDTO.getMeetingId()));

		meeting.setDate(ControllerUtils.setValue(meeting.getDate(), meetingDTO.getDate()));

		meeting.setLocation(ControllerUtils.setValue(meeting.getLocation(), meetingDTO.getLocation()));

		meeting.setAgenda(ControllerUtils.setValue(meeting.getAgenda(), meetingDTO.getAgenda()));



        meeting = meetingDao.save(meeting);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public MeetingDTO getMeetingDTOById(Integer meetingId) {
	
		Meeting meeting = meetingDao.getById(meetingId);
			
		
		MeetingConvertCriteriaDTO convertCriteria = new MeetingConvertCriteriaDTO();
		return(this.convertMeetingToMeetingDTO(meeting,convertCriteria));
	}







}

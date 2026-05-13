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
import com.northstarcapital.dao.BoardMemberDAO;
import com.northstarcapital.domain.BoardMember;
import com.northstarcapital.dto.BoardMemberDTO;
import com.northstarcapital.dto.BoardMemberSearchDTO;
import com.northstarcapital.dto.BoardMemberPageDTO;
import com.northstarcapital.dto.BoardMemberConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.BoardMemberService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class BoardMemberServiceImpl extends GenericServiceImpl<BoardMember, Integer> implements BoardMemberService {

    private final static Logger logger = LoggerFactory.getLogger(BoardMemberServiceImpl.class);

	@Autowired
	BoardMemberDAO boardMemberDao;

	


	@Override
	public GenericDAO<BoardMember, Integer> getDAO() {
		return (GenericDAO<BoardMember, Integer>) boardMemberDao;
	}
	
	public List<BoardMember> findAll () {
		List<BoardMember> boardMembers = boardMemberDao.findAll();
		
		return boardMembers;	
		
	}

	public ResultDTO addBoardMember(BoardMemberDTO boardMemberDTO, RequestDTO requestDTO) {

		BoardMember boardMember = new BoardMember();

		boardMember.setBoardMemberId(boardMemberDTO.getBoardMemberId());


		boardMember.setBoardRole(boardMemberDTO.getBoardRole());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		boardMember = boardMemberDao.save(boardMember);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<BoardMember> getAllBoardMembers(Pageable pageable) {
		return boardMemberDao.findAll(pageable);
	}

	public Page<BoardMember> getAllBoardMembers(Specification<BoardMember> spec, Pageable pageable) {
		return boardMemberDao.findAll(spec, pageable);
	}

	public ResponseEntity<BoardMemberPageDTO> getBoardMembers(BoardMemberSearchDTO boardMemberSearchDTO) {
	
			Integer boardMemberId = boardMemberSearchDTO.getBoardMemberId(); 
 			String boardRole = boardMemberSearchDTO.getBoardRole(); 
 			String sortBy = boardMemberSearchDTO.getSortBy();
			String sortOrder = boardMemberSearchDTO.getSortOrder();
			String searchQuery = boardMemberSearchDTO.getSearchQuery();
			Integer page = boardMemberSearchDTO.getPage();
			Integer size = boardMemberSearchDTO.getSize();

	        Specification<BoardMember> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, boardMemberId, "boardMemberId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, boardRole, "boardRole"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("boardRole")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<BoardMember> boardMembers = this.getAllBoardMembers(spec, pageable);
		
		//System.out.println(String.valueOf(boardMembers.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(boardMembers.getTotalPages()));
		
		List<BoardMember> boardMembersList = boardMembers.getContent();
		
		BoardMemberConvertCriteriaDTO convertCriteria = new BoardMemberConvertCriteriaDTO();
		List<BoardMemberDTO> boardMemberDTOs = this.convertBoardMembersToBoardMemberDTOs(boardMembersList,convertCriteria);
		
		BoardMemberPageDTO boardMemberPageDTO = new BoardMemberPageDTO();
		boardMemberPageDTO.setBoardMembers(boardMemberDTOs);
		boardMemberPageDTO.setTotalElements(boardMembers.getTotalElements());
		return ResponseEntity.ok(boardMemberPageDTO);
	}

	public List<BoardMemberDTO> convertBoardMembersToBoardMemberDTOs(List<BoardMember> boardMembers, BoardMemberConvertCriteriaDTO convertCriteria) {
		
		List<BoardMemberDTO> boardMemberDTOs = new ArrayList<BoardMemberDTO>();
		
		for (BoardMember boardMember : boardMembers) {
			boardMemberDTOs.add(convertBoardMemberToBoardMemberDTO(boardMember,convertCriteria));
		}
		
		return boardMemberDTOs;

	}
	
	public BoardMemberDTO convertBoardMemberToBoardMemberDTO(BoardMember boardMember, BoardMemberConvertCriteriaDTO convertCriteria) {
		
		BoardMemberDTO boardMemberDTO = new BoardMemberDTO();
		
		boardMemberDTO.setBoardMemberId(boardMember.getBoardMemberId());

	
		boardMemberDTO.setBoardRole(boardMember.getBoardRole());

	

		
		return boardMemberDTO;
	}

	public ResultDTO updateBoardMember(BoardMemberDTO boardMemberDTO, RequestDTO requestDTO) {
		
		BoardMember boardMember = boardMemberDao.getById(boardMemberDTO.getBoardMemberId());

		boardMember.setBoardMemberId(ControllerUtils.setValue(boardMember.getBoardMemberId(), boardMemberDTO.getBoardMemberId()));

		boardMember.setBoardRole(ControllerUtils.setValue(boardMember.getBoardRole(), boardMemberDTO.getBoardRole()));



        boardMember = boardMemberDao.save(boardMember);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public BoardMemberDTO getBoardMemberDTOById(Integer boardMemberId) {
	
		BoardMember boardMember = boardMemberDao.getById(boardMemberId);
			
		
		BoardMemberConvertCriteriaDTO convertCriteria = new BoardMemberConvertCriteriaDTO();
		return(this.convertBoardMemberToBoardMemberDTO(boardMember,convertCriteria));
	}







}

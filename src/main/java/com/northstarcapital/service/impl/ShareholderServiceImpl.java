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
import com.northstarcapital.dao.ShareholderDAO;
import com.northstarcapital.domain.Shareholder;
import com.northstarcapital.dto.ShareholderDTO;
import com.northstarcapital.dto.ShareholderSearchDTO;
import com.northstarcapital.dto.ShareholderPageDTO;
import com.northstarcapital.dto.ShareholderConvertCriteriaDTO;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import com.northstarcapital.service.ShareholderService;
import com.northstarcapital.util.ControllerUtils;





@Service
public class ShareholderServiceImpl extends GenericServiceImpl<Shareholder, Integer> implements ShareholderService {

    private final static Logger logger = LoggerFactory.getLogger(ShareholderServiceImpl.class);

	@Autowired
	ShareholderDAO shareholderDao;

	


	@Override
	public GenericDAO<Shareholder, Integer> getDAO() {
		return (GenericDAO<Shareholder, Integer>) shareholderDao;
	}
	
	public List<Shareholder> findAll () {
		List<Shareholder> shareholders = shareholderDao.findAll();
		
		return shareholders;	
		
	}

	public ResultDTO addShareholder(ShareholderDTO shareholderDTO, RequestDTO requestDTO) {

		Shareholder shareholder = new Shareholder();

		shareholder.setShareholderId(shareholderDTO.getShareholderId());


		shareholder.setName(shareholderDTO.getName());


		shareholder.setSharesOwned(shareholderDTO.getSharesOwned());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		shareholder = shareholderDao.save(shareholder);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Shareholder> getAllShareholders(Pageable pageable) {
		return shareholderDao.findAll(pageable);
	}

	public Page<Shareholder> getAllShareholders(Specification<Shareholder> spec, Pageable pageable) {
		return shareholderDao.findAll(spec, pageable);
	}

	public ResponseEntity<ShareholderPageDTO> getShareholders(ShareholderSearchDTO shareholderSearchDTO) {
	
			Integer shareholderId = shareholderSearchDTO.getShareholderId(); 
 			String name = shareholderSearchDTO.getName(); 
  			String sortBy = shareholderSearchDTO.getSortBy();
			String sortOrder = shareholderSearchDTO.getSortOrder();
			String searchQuery = shareholderSearchDTO.getSearchQuery();
			Integer page = shareholderSearchDTO.getPage();
			Integer size = shareholderSearchDTO.getSize();

	        Specification<Shareholder> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, shareholderId, "shareholderId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Shareholder> shareholders = this.getAllShareholders(spec, pageable);
		
		//System.out.println(String.valueOf(shareholders.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(shareholders.getTotalPages()));
		
		List<Shareholder> shareholdersList = shareholders.getContent();
		
		ShareholderConvertCriteriaDTO convertCriteria = new ShareholderConvertCriteriaDTO();
		List<ShareholderDTO> shareholderDTOs = this.convertShareholdersToShareholderDTOs(shareholdersList,convertCriteria);
		
		ShareholderPageDTO shareholderPageDTO = new ShareholderPageDTO();
		shareholderPageDTO.setShareholders(shareholderDTOs);
		shareholderPageDTO.setTotalElements(shareholders.getTotalElements());
		return ResponseEntity.ok(shareholderPageDTO);
	}

	public List<ShareholderDTO> convertShareholdersToShareholderDTOs(List<Shareholder> shareholders, ShareholderConvertCriteriaDTO convertCriteria) {
		
		List<ShareholderDTO> shareholderDTOs = new ArrayList<ShareholderDTO>();
		
		for (Shareholder shareholder : shareholders) {
			shareholderDTOs.add(convertShareholderToShareholderDTO(shareholder,convertCriteria));
		}
		
		return shareholderDTOs;

	}
	
	public ShareholderDTO convertShareholderToShareholderDTO(Shareholder shareholder, ShareholderConvertCriteriaDTO convertCriteria) {
		
		ShareholderDTO shareholderDTO = new ShareholderDTO();
		
		shareholderDTO.setShareholderId(shareholder.getShareholderId());

	
		shareholderDTO.setName(shareholder.getName());

	
		shareholderDTO.setSharesOwned(shareholder.getSharesOwned());

	

		
		return shareholderDTO;
	}

	public ResultDTO updateShareholder(ShareholderDTO shareholderDTO, RequestDTO requestDTO) {
		
		Shareholder shareholder = shareholderDao.getById(shareholderDTO.getShareholderId());

		shareholder.setShareholderId(ControllerUtils.setValue(shareholder.getShareholderId(), shareholderDTO.getShareholderId()));

		shareholder.setName(ControllerUtils.setValue(shareholder.getName(), shareholderDTO.getName()));

		shareholder.setSharesOwned(ControllerUtils.setValue(shareholder.getSharesOwned(), shareholderDTO.getSharesOwned()));



        shareholder = shareholderDao.save(shareholder);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ShareholderDTO getShareholderDTOById(Integer shareholderId) {
	
		Shareholder shareholder = shareholderDao.getById(shareholderId);
			
		
		ShareholderConvertCriteriaDTO convertCriteria = new ShareholderConvertCriteriaDTO();
		return(this.convertShareholderToShareholderDTO(shareholder,convertCriteria));
	}







}

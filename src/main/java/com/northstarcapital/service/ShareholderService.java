package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.Shareholder;
import com.northstarcapital.dto.ShareholderDTO;
import com.northstarcapital.dto.ShareholderSearchDTO;
import com.northstarcapital.dto.ShareholderPageDTO;
import com.northstarcapital.dto.ShareholderConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ShareholderService extends GenericService<Shareholder, Integer> {

	List<Shareholder> findAll();

	ResultDTO addShareholder(ShareholderDTO shareholderDTO, RequestDTO requestDTO);

	ResultDTO updateShareholder(ShareholderDTO shareholderDTO, RequestDTO requestDTO);

    Page<Shareholder> getAllShareholders(Pageable pageable);

    Page<Shareholder> getAllShareholders(Specification<Shareholder> spec, Pageable pageable);

	ResponseEntity<ShareholderPageDTO> getShareholders(ShareholderSearchDTO shareholderSearchDTO);
	
	List<ShareholderDTO> convertShareholdersToShareholderDTOs(List<Shareholder> shareholders, ShareholderConvertCriteriaDTO convertCriteria);

	ShareholderDTO getShareholderDTOById(Integer shareholderId);







}






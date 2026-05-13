package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.Advisor;
import com.northstarcapital.dto.AdvisorDTO;
import com.northstarcapital.dto.AdvisorSearchDTO;
import com.northstarcapital.dto.AdvisorPageDTO;
import com.northstarcapital.dto.AdvisorConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AdvisorService extends GenericService<Advisor, Integer> {

	List<Advisor> findAll();

	ResultDTO addAdvisor(AdvisorDTO advisorDTO, RequestDTO requestDTO);

	ResultDTO updateAdvisor(AdvisorDTO advisorDTO, RequestDTO requestDTO);

    Page<Advisor> getAllAdvisors(Pageable pageable);

    Page<Advisor> getAllAdvisors(Specification<Advisor> spec, Pageable pageable);

	ResponseEntity<AdvisorPageDTO> getAdvisors(AdvisorSearchDTO advisorSearchDTO);
	
	List<AdvisorDTO> convertAdvisorsToAdvisorDTOs(List<Advisor> advisors, AdvisorConvertCriteriaDTO convertCriteria);

	AdvisorDTO getAdvisorDTOById(Integer advisorId);







}






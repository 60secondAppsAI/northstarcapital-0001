package com.northstarcapital.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.northstarcapital.domain.Manager;
import com.northstarcapital.dto.ManagerDTO;
import com.northstarcapital.dto.ManagerSearchDTO;
import com.northstarcapital.dto.ManagerPageDTO;
import com.northstarcapital.dto.ManagerConvertCriteriaDTO;
import com.northstarcapital.service.GenericService;
import com.northstarcapital.dto.common.RequestDTO;
import com.northstarcapital.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ManagerService extends GenericService<Manager, Integer> {

	List<Manager> findAll();

	ResultDTO addManager(ManagerDTO managerDTO, RequestDTO requestDTO);

	ResultDTO updateManager(ManagerDTO managerDTO, RequestDTO requestDTO);

    Page<Manager> getAllManagers(Pageable pageable);

    Page<Manager> getAllManagers(Specification<Manager> spec, Pageable pageable);

	ResponseEntity<ManagerPageDTO> getManagers(ManagerSearchDTO managerSearchDTO);
	
	List<ManagerDTO> convertManagersToManagerDTOs(List<Manager> managers, ManagerConvertCriteriaDTO convertCriteria);

	ManagerDTO getManagerDTOById(Integer managerId);







}






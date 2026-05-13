package com.northstarcapital.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ManagerPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<ManagerDTO> managers;
}






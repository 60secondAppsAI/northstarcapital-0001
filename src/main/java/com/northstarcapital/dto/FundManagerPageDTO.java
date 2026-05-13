package com.northstarcapital.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class FundManagerPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<FundManagerDTO> fundManagers;
}






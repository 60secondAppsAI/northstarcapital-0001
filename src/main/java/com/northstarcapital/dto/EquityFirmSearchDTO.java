package com.northstarcapital.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class EquityFirmSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer equityFirmId;
	
	private String name;
	
	private Date foundingDate;
	
	private String headquarters;
	
}

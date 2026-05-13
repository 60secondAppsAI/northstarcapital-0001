package com.northstarcapital.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class CompanyPerformanceDTO {

	private Integer companyPerformanceId;

	private Date date;

	private double revenue;

	private double profit;






}

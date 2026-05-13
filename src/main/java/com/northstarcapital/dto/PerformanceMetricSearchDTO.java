package com.northstarcapital.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PerformanceMetricSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer performanceMetricId;
	
	private String metricName;
	
	private double metricValue;
	
	private Date evaluationDate;
	
}

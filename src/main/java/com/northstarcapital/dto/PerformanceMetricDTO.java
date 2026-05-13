package com.northstarcapital.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class PerformanceMetricDTO {

	private Integer performanceMetricId;

	private String metricName;

	private double metricValue;

	private Date evaluationDate;






}

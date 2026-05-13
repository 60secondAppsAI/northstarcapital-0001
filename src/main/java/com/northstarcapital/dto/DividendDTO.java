package com.northstarcapital.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class DividendDTO {

	private Integer dividendId;

	private Date declarationDate;

	private Date payoutDate;

	private double amountPerShare;






}

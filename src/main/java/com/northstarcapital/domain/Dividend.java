package com.northstarcapital.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;



@Entity
@Table(name="dividends")
@Getter @Setter @NoArgsConstructor
public class Dividend {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="dividend_id")
	private Integer dividendId;
    
  	@Column(name="declaration_date")
	private Date declarationDate;
    
  	@Column(name="payout_date")
	private Date payoutDate;
    
  	@Column(name="amount_per_share")
	private double amountPerShare;
    
	




}

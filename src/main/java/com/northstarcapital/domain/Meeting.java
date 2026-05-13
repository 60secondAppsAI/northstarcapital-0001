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
@Table(name="meetings")
@Getter @Setter @NoArgsConstructor
public class Meeting {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="meeting_id")
	private Integer meetingId;
    
  	@Column(name="date")
	private Date date;
    
  	@Column(name="location")
	private String location;
    
  	@Column(name="agenda")
	private String agenda;
    
	




}

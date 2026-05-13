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
@Table(name="legal_entitys")
@Getter @Setter @NoArgsConstructor
public class LegalEntity {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="legal_entity_id")
	private Integer legalEntityId;
    
  	@Column(name="name")
	private String name;
    
  	@Column(name="formation_date")
	private Date formationDate;
    
  	@Column(name="jurisdiction")
	private String jurisdiction;
    
	




}

package tech.csm.citizenCRUD.entity;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter 
@Setter
public class State implements Serializable {
	
	@Id
	private Integer id;
	
	private String name;
	
	@ManyToOne
	@JoinColumn(name = "country_id")
	private Country country;
	
}

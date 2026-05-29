package tech.csm.citizenCRUD.entity;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter @Setter @ToString
public class Country implements Serializable {
	
	@Id
	private Integer id;
	
	private String name;

}

package com.anshTechnology.hibernet_curd_using_jpql.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NamedQuery(name = "deleteJPQL", query = "delete from Employee where eid<=:eid")
@NoArgsConstructor // HIBERNATE USE INTERNALLY DEFAULT CONSTRUCTOR
public class Employee {
    
	@Id
	@Column(name = "id")
	private int eid;
	@Column(name = "name")
	private String ename;
	@Column(name = "address")
	private String eaddress;
	@Column(name = "salary")
	private int esalary;
}

package entity;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;

@Entity
public class Employee {
	
	@EmbeddedId
	private EmployeeId empid;
	
	public EmployeeId getEmpid() {
		return empid;
	}

	public void setEmpid(EmployeeId empid) {
		this.empid = empid;
	}

	private String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}

package entity;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Save {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		EmployeeId eid= new EmployeeId();
		eid.setEmail("jay@gmail.com");
		eid.setPhone(758563822);
		
		Employee emp = new Employee();
		emp.setEmpid(eid);
		emp.setName("Jay");
		
		et.begin();
		em.persist(emp);
		et.commit();
		
		System.out.println("Saved");
		
	}

}

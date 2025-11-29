package crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.Patient;

public class Update {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Patient patient = em.find(Patient.class, 101);
		
		if(patient!=null) {
			patient.setDisease("dengue");
			
			et.begin();
			em.merge(patient);
			et.commit();
			System.out.println("Record updated succesfully");
			
		}else {
			System.out.println("Patient not found");
		}
	}

}

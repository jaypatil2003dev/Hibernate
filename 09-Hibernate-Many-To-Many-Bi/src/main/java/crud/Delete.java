package crud;

import java.util.Iterator;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.Doctor;
import entity.Patient;

public class Delete {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Patient patient = em.find(Patient.class, 101);
		
		Doctor doctor = em.find(Doctor.class, 1);
		
		if(doctor!=null && patient!=null) {
			et.begin();

     	    doctor.getPatient().remove(patient);
	
			em.remove(patient);
			et.commit();
			System.out.println("removed");
		}else {
			System.out.println("Not found");
		}
		
		
	}

}

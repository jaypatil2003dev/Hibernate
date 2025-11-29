package crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.Doctor;
import entity.Patient;

public class FetchByPatient {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		Patient patient = em.find(Patient.class, 101);
		
		
		
		if(patient!=null) {
			System.out.println(patient.getPid());
			System.out.println(patient.getName());
			System.out.println(patient.getDisease());
			
			List<Doctor> doctor;
			
			
			
			
			
			
		}else {
			System.out.println("Not found");
		}
	}

}

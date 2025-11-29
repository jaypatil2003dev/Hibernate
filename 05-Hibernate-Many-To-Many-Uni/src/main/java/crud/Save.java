package crud;

import java.util.Arrays;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.Doctor;
import entity.Patient;

public class Save {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Doctor doctor= new Doctor();
		doctor.setDid(01);
		doctor.setName("Andrew");
		doctor.setDegree("MBBS");
		
		Patient patient1 = new Patient();
		patient1.setPid(101);
		patient1.setName("Glen");
		patient1.setDisease("Maleria");
		
		Patient patient2 = new Patient();
		patient2.setPid(102);
		patient2.setName("Max");
		patient2.setDisease("Fever");
		
		doctor.setPatient(Arrays.asList(patient1,patient2));
		
		et.begin();
		em.persist(doctor);
		em.persist(patient1);
		em.persist(patient2);
		et.commit();
		System.out.println("Record saved successfully");
		
	}

}

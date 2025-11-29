package crud;

import java.util.Arrays;
import java.util.List;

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
		
		Doctor doctor2 = new Doctor();
		doctor2.setDid(02);
		doctor2.setName("Roman");
		doctor2.setDegree("MS");
		
		Patient patient1 = new Patient();
		patient1.setPid(101);
		patient1.setName("Glen");
		patient1.setDisease("Maleria");
		
		Patient patient2 = new Patient();
		patient2.setPid(102);
		patient2.setName("Max");
		patient2.setDisease("Fever");
		
		Patient patient3 = new Patient();
		patient3.setPid(103);
		patient3.setName("Pratik");
		patient3.setDisease("High-Fever");
		
		doctor.setPatient(Arrays.asList(patient1,patient2));
		
		doctor2.setPatient(Arrays.asList(patient3));
		
		
		et.begin();
		em.persist(doctor);
		em.persist(doctor2);
		em.persist(patient1);
		em.persist(patient2);
		em.persist(patient3);
		et.commit();
		System.out.println("Record saved successfully");
		
	}

}

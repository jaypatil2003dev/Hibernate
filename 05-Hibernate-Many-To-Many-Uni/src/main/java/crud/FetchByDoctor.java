package crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.Doctor;
import entity.Patient;

public class FetchByDoctor {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Doctor doc = em.find(Doctor.class, 1);
		
		if(doc!=null) {
			System.out.println("========Doctor=======");
			System.out.println(doc.getDid());
			System.out.println(doc.getName());
			System.out.println(doc.getDegree());
			
			System.out.println("=========Patients========");
			
			List<Patient>patients = doc.getPatient();
			
			for(Patient patient: patients) {
				System.out.println(patient.getPid());
				System.out.println(patient.getName());
				System.out.println(patient.getDisease());
				System.out.println("-----------------------");
			}
			
		}else {
			System.out.println("Not found");
		}
		
	}

}

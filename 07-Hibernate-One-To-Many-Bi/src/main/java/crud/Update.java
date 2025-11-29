package crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.College;
import entity.Students;

public class Update {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
//		Students student =em.find(Students.class, 103);
//		
//		if(student !=null) {
//			student.setStd("7");
//			
//			et.begin();
//			em.merge(student);
//			et.commit();
//			System.out.println("Student updated");
//		}else {
//			System.out.println("Not found");
//		}
		
		College college = em.find(College.class, 111);
		
		if(college!=null) {
			college.setName("Lord");
			et.begin();
			em.merge(college);
			et.commit();
			System.out.println("College updated");
		}else {
			System.out.println("Not found");
		}
	}

}

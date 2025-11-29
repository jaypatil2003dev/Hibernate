package crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.College;
import entity.Students;

public class FetchByStudents {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		Students student = em.find(Students.class, 101);
		
		if(student!=null) {
		     System.out.println("==========Student==========");
		     System.out.println(student.getSid());
		     System.out.println(student.getName());
		     System.out.println(student.getStd());
		     
		     College college = student.getCollege();
		     System.out.println("==========College=========");
		     System.out.println(college.getCid());
		     System.out.println(college.getName());
		     System.out.println(college.getAddress());
		     
		     
		}else {
			System.out.println("Not found");
		}
		
	}

}

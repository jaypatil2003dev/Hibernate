package crud;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.College;
import entity.Students;

public class Save {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		College college = new College();
		college.setCid(111);
		college.setName("Lord Ganesha");
		college.setAddress("Jamner");
		
		Students stu1 = new Students();
		stu1.setSid(101);
		stu1.setName("Jay");
		stu1.setStd("10");
		stu1.setCollege(college);
		
		
		Students stu2 = new Students();
		stu2.setSid(102);
		stu2.setName("Vivek");
		stu2.setStd("10");
		stu2.setCollege(college);
		
		Students stu3 = new Students();
		stu3.setSid(103);
		stu3.setName("Sumit");
		stu3.setStd("10");
		stu3.setCollege(college);
		
		
//		List<Students> student=new ArrayList<Students>();
//		student.add(stu1);
//		student.add(stu2);
//		student.add(stu3);
//		
		
		et.begin();
		em.persist(college);
		em.persist(stu1);
		em.persist(stu2);
		em.persist(stu3);
		et.commit();
		
		
	}

}

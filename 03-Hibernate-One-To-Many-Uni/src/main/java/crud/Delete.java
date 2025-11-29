package crud;

import java.util.Iterator;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import antlr.collections.List;
import entity.College;
import entity.Students;

public class Delete {
	public static void main(String[] args) {
		 EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		 EntityManager em = emf.createEntityManager();
		 EntityTransaction et = em.getTransaction();
		 
		 College college = em.find(College.class, 111);
		 if(college!=null) {
			 college.getStudent().removeIf(s -> s.getSid()==102);
			 System.out.println("Record deleted");
		 }else {
			 System.out.println("Not found");
		 }
		 
//		 List<Students> students = college.getStudent();
//
//		 Iterator<Students> iterator = students.iterator();
//		 while (iterator.hasNext()) {
//		     Students s = iterator.next();
//		     if (s.getSid() == 102) {
//		         iterator.remove();   
//		     }
//		 }

		 
		 Students stu=em.find(Students.class, 102);
		 
		 if(stu!=null) {
			 et.begin();
			 em.remove(stu);
			 et.commit();
			 System.out.println("Deleted");
		 }else {
			 System.out.println("Not found");
		 }
	}

}

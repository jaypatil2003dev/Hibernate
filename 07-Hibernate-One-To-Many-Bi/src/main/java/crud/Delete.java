package crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.Students;

public class Delete {
	public static void main(String[] args) {
	    EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	    EntityManager em = emf.createEntityManager();
	    EntityTransaction et = em.getTransaction();
	    
	    Students student = em.find(Students.class, 102);
	    
	    if(student!=null) {
	    	et.begin();
	    	em.remove(student);
	    	et.commit();
	    	System.out.println("Deleted");
	    }else {
	    	System.out.println("Not found");
	    }

	}
}

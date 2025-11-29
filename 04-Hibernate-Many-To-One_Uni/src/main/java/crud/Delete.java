package crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.Reviews;

public class Delete {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Reviews review=em.find(Reviews.class, 10);
		
		if(review!=null) {
			et.begin();
			em.remove(review);
			et.commit();
			System.out.println("Review deleted successfully");
		}else {
			System.out.println("Not found");
		}
		
	}

}

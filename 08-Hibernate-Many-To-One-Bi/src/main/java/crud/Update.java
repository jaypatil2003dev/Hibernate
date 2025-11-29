package crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.Reviews;

public class Update {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Reviews review= em.find(Reviews.class, 10);
		
		if(review!=null) {
			review.setMessage("Bad design");
			et.begin();
			em.merge(review);
			et.commit();
			System.out.println("Record updated");
		}else {
			System.out.println("Not found");
		}
		
	}

}

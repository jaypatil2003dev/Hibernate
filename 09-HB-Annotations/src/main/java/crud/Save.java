package crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Save {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		User user = new User();
		user.setName("Rahul");
		user.setEmail("rahul@gmail.com");
		user.setPhone(244545478);
		
		et.begin();
		em.persist(user);
		et.commit();
		
		System.out.println("Record saved");
		
	}

}

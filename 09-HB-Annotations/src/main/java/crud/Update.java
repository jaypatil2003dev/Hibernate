package crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Update {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		User user = em.find(User.class, 1);
		
		if(user!=null) {
			user.setEmail("kohli@gmail.com");
			et.begin();
			em.merge(user);
			et.commit();
			
			System.out.println("record updated");
			
		}else {
			System.out.println("Not found");
		}
		
	}

}

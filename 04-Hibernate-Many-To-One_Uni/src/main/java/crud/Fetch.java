package crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.Product;
import entity.Reviews;

public class Fetch {
	
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		Reviews review = em.find(Reviews.class, 1);
				
		if(review!=null) {
			System.out.println("==========Review=========");
			System.out.println(review.getRid());
			System.out.println(review.getMessage());
			
			Product product = review.getProduct();
			
			System.out.println("==========Product==========");
			System.out.println(product.getPid());
			System.out.println(product.getName());
			System.out.println(product.getPrice());
			System.out.println("-----------------------------");
			  
		}else {
			System.out.println("not found");
		}
		
		
	}

}

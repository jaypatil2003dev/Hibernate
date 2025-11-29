package crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.Product;
import entity.Reviews;

public class FetchByProduct {
	
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
        Product product = em.find(Product.class, 101);
		
		if(product!=null) {
			System.out.println("==========Product=========");
			System.out.println(product.getPid());
			System.out.println(product.getName());
			System.out.println(product.getPrice());
			
			
			System.out.println("==========Review==========");
			List<Reviews> review = product.getReviews();
		    for(Reviews rev :review) {
		    	System.out.println(rev.getRid());
		    	System.out.println(rev.getMessage());
		    }
			
			System.out.println("-----------------------------");
			  
		}else {
			System.out.println("not found");
		}
		
		
	}

}

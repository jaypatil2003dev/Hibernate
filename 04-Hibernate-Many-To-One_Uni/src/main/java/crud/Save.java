package crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.Product;
import entity.Reviews;

public class Save {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Product p1=new Product();
		p1.setPid(101);
		p1.setName("Iphone");
		p1.setPrice(70000);
		
		Reviews r1= new Reviews();
		r1.setRid(1);
		r1.setMessage("Great design");
		r1.setProduct(p1);
		
		Reviews r2= new Reviews();
		r2.setRid(2);
		r2.setMessage("Average Camera");
		r2.setProduct(p1);
		
		Reviews r3= new Reviews();
		r3.setRid(3);
		r3.setMessage("Too costly");
		r3.setProduct(p1);
		
		Product p2=new Product();
		p2.setPid(102);
		p2.setName("Laptop");
		p2.setPrice(90000);
		
		Reviews r11= new Reviews();
		r11.setRid(10);
		r11.setMessage("Slim design");
		r11.setProduct(p2);
		
		Reviews r22= new Reviews();
		r22.setRid(20);
		r22.setMessage("Average Camera");
		r22.setProduct(p2);
		
		Reviews r33= new Reviews();
		r33.setRid(30);
		r33.setMessage("Worthy");
		r33.setProduct(p2);
		
		et.begin();
		em.persist(p1);
		em.persist(r1);
		em.persist(r2);
		em.persist(r3);
		em.persist(p2);
		em.persist(r11);
		em.persist(r22);
		em.persist(r33);
		et.commit();
		
		System.out.println("Record saved");
	}

}

package crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.Car;
import entity.Engine;

public class Save {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Car car=new Car();
		car.setCid(02);
		car.setName("Nexon");
		car.setPrice(900000);
		
		Engine engine = new Engine();
		engine.setEid(102);
		engine.setCc(120000);
		
		car.setEngine(engine);
		
		et.begin();
		em.persist(car);
		em.persist(engine);
		et.commit();
		
		System.out.println("Record saved");
	}

}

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
		
		Car car = new Car();
		car.setCid(10);
		car.setBrand("Tata");
		car.setPrice(723533);
		
		
		Engine engine = new Engine();
		engine.setEid(111);
		engine.setCc(1000);
		
		car.setEngine(engine);

		
		et.begin();
		em.persist(car);
		et.commit();
		
		
		System.out.println("saved");
		
		
	}

}

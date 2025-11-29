package crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.Car;
import entity.Engine;

public class FetchByCar {
	
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		Car car = em.find(Car.class, 1);
		
		if(car!=null) {
			System.out.println("==========Car==========");
			System.out.println(car.getCid());
			System.out.println(car.getName());
			System.out.println(car.getPrice());
			
			Engine engine = car.getEngine();
			System.out.println("==========Engine=========");
			System.out.println(engine.getEid());
			System.out.println(engine.getCc());
			System.out.println("--------------------------");
		}else {
			System.out.println("Not found");
		}
	}

}

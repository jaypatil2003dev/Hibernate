package crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.Car;

public class Update {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Car car = em.find(Car.class, 2);
		
		if(car!=null) {
			car.setName("Safari");
			et.begin();
			em.merge(car);
			et.commit();
			System.out.println("Updated succesfully");
		}else {
			System.out.println("Not found");
		}
	}

}

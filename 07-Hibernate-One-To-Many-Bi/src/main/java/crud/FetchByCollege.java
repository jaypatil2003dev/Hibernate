package crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.College;
import entity.Students;

public class FetchByCollege {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		College college = em.find(College.class, 111);
		
		if(college !=null) {
			System.out.println("===========College===========");
			System.out.println(college.getCid());
			System.out.println(college.getName());
			System.out.println(college.getAddress());
			
			List<Students> student = college.getStudent();
			System.out.println("=========Students=========");
			for(Students stu : student) {
				System.out.println(stu.getSid());
				System.out.println(stu.getName());
				System.out.println(stu.getStd());
				System.out.println("------------------------");
			}
		}else {
			System.out.println("Not found");
		}
	}

}

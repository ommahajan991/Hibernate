package hibernateconnection;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class Example4 {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("postgres");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();

		String jpql = "select e from Employee e where e.id=?1";
		Query query = entityManager.createQuery(jpql);
		query.setParameter(1, 2);
		List list = query.getResultList();
		list.stream().forEach(System.out::println);

//		String jpql = "select e from Employee e where e.id=:a";
//		Query query = entityManager.createQuery(jpql);
//		query.setParameter("a", 2);
//		List list = query.getResultList();
//		list.stream().forEach(System.out::println);
	}

}

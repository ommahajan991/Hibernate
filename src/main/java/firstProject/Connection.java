package firstProject;

import javax.persistence.EntityManager;
import javax.persistence.Persistence;

public class Connection {
	
	public static EntityManager getEntityConnection() {
		return Persistence.createEntityManagerFactory("postgres").createEntityManager();
	}
}

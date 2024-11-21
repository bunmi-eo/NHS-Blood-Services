package Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SearchRepositoryImpl implements SearchRepositoryCustom {

    @Autowired
    private EntityManager entityManager;

    @Override
    public List<String> searchUsers(String name) {
        String queryStr = "SELECT d.name FROM User d WHERE d.name LIKE :name";
        TypedQuery<String> query = entityManager.createQuery(queryStr, String.class);
        query.setParameter("name", "%" + name + "%");
        return query.getResultList();
    }
}
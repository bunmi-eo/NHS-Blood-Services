package Repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SearchRepositoryImpl implements SearchRepositoryCustom {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<String> searchUsers(String name) {
        String sql = "SELECT name FROM User WHERE name LIKE ?";
        return jdbcTemplate.queryForList(sql, new Object[]{"%" + name + "%"}, String.class);
    }
}
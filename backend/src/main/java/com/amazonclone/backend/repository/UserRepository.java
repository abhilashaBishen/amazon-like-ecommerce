
package com.amazonclone.backend.repository;

import java.util.List;
import java.util.Map;
import java.sql.Statement;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Map<String, Object>> findAll() {
        String sql = "SELECT id, name, email, created_at FROM users ORDER BY id";
        return jdbcTemplate.queryForList(sql);
    }

    // Insert a new user and return the generated ID
    public Long insertUser(String name, String email, String passwordHash) {

        String sql = """
                INSERT INTO users (name, email, password_hash)
                VALUES (?, ?, ?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            var ps = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, passwordHash);

            return ps;
        }, keyHolder);

        return keyHolder.getKey().longValue();
    }

    // Find role ID using its name
    public Long findRoleIdByName(String roleName) {

        String sql = "SELECT id FROM roles WHERE name = ?";

        return jdbcTemplate.queryForObject(
                sql,
                Long.class,
                roleName);
    }

}

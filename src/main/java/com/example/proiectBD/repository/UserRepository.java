package com.example.proiectBD.repository;

import com.example.proiectBD.model.UserLogin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public UserLogin findByEmailAndPassword(String email, String password) {
        try {
            String sql = "SELECT * FROM UserLogin WHERE email = ? AND password_hash = ?";

            return jdbcTemplate.queryForObject(sql,
                    new BeanPropertyRowMapper<>(UserLogin.class),
                    email, password);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Eroare la login: " + e.getMessage());

            return null;
        }
    }
}
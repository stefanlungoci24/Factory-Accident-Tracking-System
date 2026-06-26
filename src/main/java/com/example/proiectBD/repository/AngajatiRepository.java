package com.example.proiectBD.repository;

import com.example.proiectBD.model.Angajati;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Repository
public class AngajatiRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // 1. Interogare simpla 1 - Lista angajatilor cu numele departamentului
    public List<Angajati> findAllWithDepartment() {
        try {
            String sql = "SELECT a.*, d.denumire as numeDepartament " +
                    "FROM Angajati a " +
                    "JOIN Departament d ON a.id_departament = d.id_departament";
            return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Angajati.class));
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    // 2. Interogare simpla 2 - Cautare dupa nume cu parametru variabil
    public List<Angajati> findByName(String nume) {
        try {
            String sql = "SELECT a.*, d.denumire as numeDepartament " +
                    "FROM Angajati a " +
                    "JOIN Departament d ON a.id_departament = d.id_departament " +
                    "WHERE a.Nume LIKE ?";
            return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Angajati.class), "%" + nume + "%");
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    // 3. Interogare simpla 3 - Istoricul compensatiilor
    public List<Map<String, Object>> findEmployeeCompensations() {
        // JOIN între Angajati și Raport
        String sql = "SELECT a.Nume, a.Prenume, r.Compensatie, r.DataRaport " +
                "FROM Angajati a " +
                "JOIN Raport r ON a.id_angajat = r.id_angajat " +
                "ORDER BY r.Compensatie DESC";
        return jdbcTemplate.queryForList(sql);
    }


    // 4. Interogare complexa 1: Angajatii cu salariu peste media companiei
    public List<Angajati> findHighEarners() {
        try {
            String sql = "SELECT * FROM Angajati WHERE Salariu > (SELECT AVG(Salariu) FROM Angajati)";
            return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Angajati.class));
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    // 5. Interogare complexa 2: Audit compensatii accident
    public List<Angajati> findByMinCompensation(double suma) {
        try {
            String sql = "SELECT * FROM Angajati WHERE id_angajat IN " +
                    "(SELECT id_angajat FROM Raport WHERE Compensatie > ?)";
            return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Angajati.class), suma);
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    // INSERT
    public int save(Angajati a) {
        String sql = "INSERT INTO Angajati (id_angajat, Nume, Prenume, Sex, CNP, Functie, Telefon, Judet, dataAngajare, Salariu, dataNasterii, id_departament) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        return jdbcTemplate.update(sql,
                a.getIdAngajat(), a.getNume(), a.getPrenume(), a.getSex(),
                a.getCnp(), a.getFunctie(), a.getTelefon(), a.getJudet(),
                a.getDataAngajare(), a.getSalariu(), a.getDataNasterii(),
                a.getIdDepartament());
    }

    // DELETE
    public int deleteById(int id) {
        String sql = "DELETE FROM Angajati WHERE id_angajat = ?";
        return jdbcTemplate.update(sql, id);
    }

    public Angajati findById(int id) {
        try {
            String sql = "SELECT * FROM Angajati WHERE id_angajat = ?";
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Angajati.class), id);
        } catch (Exception e) {
            return null;
        }
    }

    // UPDATE
    public int update(Angajati a) {
        String sql = "UPDATE Angajati SET Nume = ?, Prenume = ?, Sex = ?, CNP = ?, Functie = ?, " +
                "Telefon = ?, Judet = ?, dataAngajare = ?, Salariu = ?, dataNasterii = ?, " +
                "id_departament = ? WHERE id_angajat = ?";

        return jdbcTemplate.update(sql,
                a.getNume(), a.getPrenume(), a.getSex(), a.getCnp(), a.getFunctie(),
                a.getTelefon(), a.getJudet(), a.getDataAngajare(), a.getSalariu(),
                a.getDataNasterii(), a.getIdDepartament(), a.getIdAngajat());
    }

}
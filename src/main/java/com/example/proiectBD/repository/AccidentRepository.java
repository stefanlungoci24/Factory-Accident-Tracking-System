package com.example.proiectBD.repository;

import com.example.proiectBD.model.Accident;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Map;

@Repository
public class AccidentRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // 1. Interogare simpla 4: Join Accident-Angajat-Zona pentru registru vizual
    public List<Accident> findAllWithDetails() {
        String sql = "SELECT acc.id_accident as idAccident, acc.dataAccident, acc.Ora as ora, acc.Descriere as descriere, acc.Severitate as severitate, " +
                "ang.Nume + ' ' + ang.Prenume as numeAngajat, z.denumire as numeZona " +
                "FROM Accident acc " +
                "LEFT JOIN Angajati ang ON acc.id_angajat = ang.id_angajat " +
                "LEFT JOIN Zona z ON acc.id_zona = z.id_zona";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Accident.class));
    }

    public List<Map<String, Object>> findAllZones() {
        return jdbcTemplate.queryForList("SELECT id_zona, denumire FROM Zona");
    }

    public Accident findById(int id) {
        String sql = "SELECT * FROM Accident WHERE id_accident = ?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Accident.class), id);
    }
    // INSERT
    public int save(Accident a) {
        String sql = "INSERT INTO Accident (id_accident, dataAccident, Ora, Descriere, Severitate, id_angajat, id_zona) VALUES (?, ?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, a.getIdAccident(), a.getDataAccident(), a.getOra(), a.getDescriere(), a.getSeveritate(), a.getIdAngajat(), a.getIdZona());
    }
    // UPDATE
    public int update(Accident a) {
        String sql = "UPDATE Accident SET dataAccident=?, Ora=?, Descriere=?, Severitate=?, id_angajat=?, id_zona=? WHERE id_accident=?";
        return jdbcTemplate.update(sql, a.getDataAccident(), a.getOra(), a.getDescriere(), a.getSeveritate(), a.getIdAngajat(), a.getIdZona(), a.getIdAccident());
    }
    // DELETE
    public int deleteById(int id) {
        return jdbcTemplate.update("DELETE FROM Accident WHERE id_accident = ?", id);
    }


    // 2. Interogare simpla 5: Echipamente implicate in accidente
    public List<Map<String, Object>> findEquipmentInvolvedInAccidents() {
        String sql = "SELECT e.Denumire as numeEchipament, a.Descriere as detaliiAccident " +
                "FROM Echipament e " +
                "JOIN AccidentEchipament ae ON e.id_echipament = ae.id_echipament " +
                "JOIN Accident a ON ae.id_accident = a.id_accident";
        return jdbcTemplate.queryForList(sql);
    }

    // 3. Interogare complexa 3: Nested In pentru departamente cu risc
    public List<String> findDepartmentsWithRisks() {
        String sql = "SELECT denumire FROM Departament WHERE id_departament IN " +
                "(SELECT id_departament FROM Zona WHERE id_zona IN (SELECT id_zona FROM Accident))";
        return jdbcTemplate.queryForList(sql, String.class);
    }

    // 4. Interogare comeplexa 4: Zona de mare risc
    public List<String> findMaxRiskZones() {
        try {
            String sql = "SELECT denumire FROM Zona WHERE id_zona IN " +
                    "(SELECT id_zona FROM Accident WHERE severitate = " +
                    "(SELECT MAX(severitate) FROM Accident))";
            return jdbcTemplate.queryForList(sql, String.class);
        } catch (Exception e) {
            return new java.util.ArrayList<>();
        }
    }

    // Interogare Simpla 6: Responsabilitatea pe zone
    public List<Map<String, Object>> findZonesWithDepartments() {
        try {
            String sql = "SELECT z.denumire as numeZona, d.denumire as numeDepartament " +
                    "FROM Zona z " +
                    "JOIN Departament d ON z.id_departament = d.id_departament";
            return jdbcTemplate.queryForList(sql);
        } catch (Exception e) {
            return new java.util.ArrayList<>();
        }
    }
}
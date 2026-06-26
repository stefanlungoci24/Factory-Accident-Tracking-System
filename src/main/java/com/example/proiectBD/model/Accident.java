package com.example.proiectBD.model;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import java.time.LocalTime;

public class Accident {
    private Integer idAccident;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataAccident;

    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime ora;

    private String descriere;
    private Integer severitate;
    private Integer idAngajat;
    private Integer idZona;

    private String numeAngajat;
    private String numeZona;

    public Accident() {}

    public int getIdAccident() { return idAccident; }
    public void setIdAccident(int idAccident) { this.idAccident = idAccident; }

    public LocalDate getDataAccident() { return dataAccident; }
    public void setDataAccident(LocalDate dataAccident) { this.dataAccident = dataAccident; }

    public LocalTime getOra() { return ora; }
    public void setOra(LocalTime ora) { this.ora = ora; }

    public String getDescriere() { return descriere; }
    public void setDescriere(String descriere) { this.descriere = descriere; }

    public int getSeveritate() { return severitate; }
    public void setSeveritate(int severitate) { this.severitate = severitate; }

    public String getNumeAngajat() { return numeAngajat; }
    public void setNumeAngajat(String numeAngajat) { this.numeAngajat = numeAngajat; }

    public String getNumeZona() { return numeZona; }
    public void setNumeZona(String numeZona) { this.numeZona = numeZona; }

    public Integer getIdAngajat() { return idAngajat; }
    public void setIdAngajat(Integer idAngajat) { this.idAngajat = idAngajat; }

    public Integer getIdZona() { return idZona; }
    public void setIdZona(Integer idZona) { this.idZona = idZona; }
}
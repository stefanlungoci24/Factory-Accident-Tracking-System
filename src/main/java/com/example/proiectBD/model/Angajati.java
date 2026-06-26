package com.example.proiectBD.model;

import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Angajati {
    private Integer idAngajat;
    private String nume;
    private String prenume;
    private String sex;
    private String cnp;
    private String functie;
    private String telefon;
    private String judet;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataAngajare;

    private BigDecimal salariu;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataNasterii;

    private Integer idDepartament;
    private String numeDepartament;


    public Angajati() {}

    public Integer getIdAngajat() { return idAngajat; }
    public void setIdAngajat(Integer idAngajat) { this.idAngajat = idAngajat; }

    public String getNume() { return nume; }
    public void setNume(String nume) { this.nume = nume; }

    public String getPrenume() { return prenume; }
    public void setPrenume(String prenume) { this.prenume = prenume; }

    public String getSex() { return sex; }
    public void setSex(String sex) { this.sex = sex; }

    public String getCnp() { return cnp; }
    public void setCnp(String cnp) { this.cnp = cnp; }

    public String getFunctie() { return functie; }
    public void setFunctie(String functie) { this.functie = functie; }

    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }

    public String getJudet() { return judet; }
    public void setJudet(String judet) { this.judet = judet; }

    public LocalDate getDataAngajare() { return dataAngajare; }
    public void setDataAngajare(LocalDate dataAngajare) { this.dataAngajare = dataAngajare; }

    public BigDecimal getSalariu() { return salariu; }
    public void setSalariu(BigDecimal salariu) { this.salariu = salariu; }

    public LocalDate getDataNasterii() { return dataNasterii; }
    public void setDataNasterii(LocalDate dataNasterii) { this.dataNasterii = dataNasterii; }

    public Integer getIdDepartament() { return idDepartament; }
    public void setIdDepartament(Integer idDepartament) { this.idDepartament = idDepartament; }

    public String getNumeDepartament() { return numeDepartament; }
    public void setNumeDepartament(String numeDepartament) { this.numeDepartament = numeDepartament; }
}
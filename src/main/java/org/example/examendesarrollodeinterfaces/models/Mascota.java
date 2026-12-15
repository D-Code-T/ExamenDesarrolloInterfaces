package org.example.examendesarrollodeinterfaces.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class Mascota {

    private final int id;
    private final String nombre;
    private final String especie;
    private final LocalDate fechaNacimiento;
    private final String nombreDueno;
    private final String telefonoDueno;
    private LocalDate ultimaVisita;
    private final ObservableList<Visita> visitas = FXCollections.observableArrayList();

    public Mascota(int id, String nombre, String especie, LocalDate fechaNacimiento,
                   String nombreDueno, String telefonoDueno) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.nombreDueno = nombreDueno;
        this.telefonoDueno = telefonoDueno;
    }

    public int getId() { return id; }

    public String getNombre() { return nombre; }

    public String getEspecie() { return especie; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }

    public String getNombreDueno() { return nombreDueno; }

    public String getTelefonoDueno() { return telefonoDueno; }

    public LocalDate getUltimaVisita() { return ultimaVisita; }

    public ObservableList<Visita> getVisitas() { return visitas; }

    public void addVisita(Visita visita) {
        visita.setMascota(this);
        visitas.add(visita);
        if (ultimaVisita == null || visita.getFecha().isAfter(ultimaVisita)) {
            ultimaVisita = visita.getFecha();
        }
    }

    public int getNumeroVisitas() {
        return visitas.size();
    }

    public double getCosteTotal() {
        double total = 0;
        for (Visita visita : visitas) {
            total += visita.getImporte();
        }
        return total;
    }
}

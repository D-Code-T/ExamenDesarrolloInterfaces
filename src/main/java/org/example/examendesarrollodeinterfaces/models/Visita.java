package org.example.examendesarrollodeinterfaces.models;

import java.time.LocalDate;

public class Visita {

    private final int id;
    private final LocalDate fecha;
    private final String motivo;
    private final double importe;
    private Mascota mascota;

    public Visita(int id, LocalDate fecha, String motivo, double importe) {
        this.id = id;
        this.fecha = fecha;
        this.motivo = motivo;
        this.importe = importe;
    }

    public int getId() { return id; }

    public LocalDate getFecha() { return fecha; }

    public String getMotivo() { return motivo; }

    public double getImporte() { return importe; }

    public Mascota getMascota() { return mascota; }

    public void setMascota(Mascota mascota) { this.mascota = mascota; }
}

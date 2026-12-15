package org.example.examendesarrollodeinterfaces.service;

import org.example.examendesarrollodeinterfaces.models.Mascota;
import org.example.examendesarrollodeinterfaces.models.Visita;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.List;

public class ClinicaService {

    public static final List<String> ESPECIES = List.of("Perro", "Gato", "Ave", "Conejo", "Reptil", "Otro");

    private final ObservableList<Mascota> mascotas = FXCollections.observableArrayList();
    private int siguienteIdMascota = 1;
    private int siguienteIdVisita = 1;

    public ClinicaService() {
        Mascota rex = crearMascota("Pepote", "Perro", LocalDate.of(2019, 3, 12), "Laura Gómez", "600111222");
        registrarVisita(rex, LocalDate.of(2026, 9, 10), "Vacunación anual", 45.00);
        registrarVisita(rex, LocalDate.of(2026, 11, 2), "Revisión dental", 60.50);

        Mascota misi = crearMascota("Lucaria", "Gato", LocalDate.of(2021, 6, 5), "Carlos Ruiz", "600333444");
        registrarVisita(misi, LocalDate.of(2026, 10, 20), "Esterilización", 120.00);

        Mascota luna = crearMascota("Ranni", "Perro", LocalDate.of(2023, 1, 20), "Marta Peña", null);
        registrarVisita(luna, LocalDate.of(2026, 12, 1), "Desparasitación", 25.00);

        crearMascota("Pepo", "Ave", LocalDate.of(2024, 4, 2), "Andrés Soler", "600555666");

        Mascota copito = crearMascota("Negrito", "Conejo", null, "Elena Díaz", "600777888");
        registrarVisita(copito, LocalDate.of(2026, 8, 14), "Revisión general", 30.00);
    }

    public ObservableList<Mascota> getMascotas() {
        return mascotas;
    }

    public Mascota crearMascota(String nombre, String especie, LocalDate fechaNacimiento,
                                String nombreDueno, String telefonoDueno) {
        Mascota mascota = new Mascota(siguienteIdMascota++, nombre, especie, fechaNacimiento,
                nombreDueno, telefonoDueno);
        mascotas.add(mascota);
        return mascota;
    }

    public void eliminarMascota(Mascota mascota) {
        mascotas.remove(mascota);
    }

    public Visita registrarVisita(Mascota mascota, LocalDate fecha, String motivo, double importe) {
        Visita visita = new Visita(siguienteIdVisita++, fecha, motivo, importe);
        mascota.addVisita(visita);
        return visita;
    }

    public int contarPorEspecie(String especie) {
        int total = 0;
        for (Mascota mascota : mascotas) {
            if (mascota.getEspecie().equals(especie)) {
                total++;
            }
        }
        return total;
    }

    public double totalFacturado() {
        double total = 0;
        for (Mascota mascota : mascotas) {
            total += mascota.getCosteTotal();
        }
        return total;
    }
}

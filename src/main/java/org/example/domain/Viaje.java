package org.example.domain;

import java.time.LocalDateTime;

public class Viaje {


    private Long id;
    private Usuario usuario;
    private Scooter scooter;
    private LocalDateTime fechaInicio;
    private double total;

    // Constructor vacío
    public Viaje() {}

    // Constructor lleno
    public Viaje(Long id, Usuario usuario, Scooter scooter, LocalDateTime fechaInicio, double total) {
        this.id = id;
        this.usuario = usuario;
        this.scooter = scooter;
        this.fechaInicio = fechaInicio;
        this.total = total;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public Scooter getScooter() { return scooter; }
    public void setScooter(Scooter scooter) { this.scooter = scooter; }
    public LocalDateTime getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDateTime fechaInicio) { this.fechaInicio = fechaInicio; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    @Override
    public String toString() {
        return "Viaje{" +
                "id=" + id +
                ", usuario=" + usuario +
                ", scooter=" + scooter +
                ", fechaInicio=" + fechaInicio +
                ", total=" + total +
                '}';
    }
}

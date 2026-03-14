package org.example.domain;

import java.time.LocalDateTime;

public class Scooter {


    private Long id;
    private String codigo;
    private int bateria;
    private String estado;

    // Constructor vacío
    public Scooter() {}

    // Constructor lleno
    public Scooter(Long id, String codigo, int bateria, String estado) {
        this.id = id;
        this.codigo = codigo;
        this.bateria = bateria;
        this.estado = estado;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public int getBateria() { return bateria; }
    public void setBateria(int bateria) { this.bateria = bateria; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "Scooter{" +
                "id=" + id +
                ", codigo='" + codigo + '\'' +
                ", bateria=" + bateria +
                ", estado='" + estado + '\'' +
                '}';
    }
}

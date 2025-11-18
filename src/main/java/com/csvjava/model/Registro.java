package com.csvjava.model;


import java.time.LocalTime;

public class Registro {

    private String nombre;
    private LocalTime inicio;
    private LocalTime fin;
    private long horas;

    public Registro(String nombre, LocalTime inicio, LocalTime fin, long horas) {
        this.nombre = nombre;
        this.inicio = inicio;
        this.fin = fin;
        this.horas = horas;
    }

    public String getNombre() { return nombre; }
    public LocalTime getInicio() { return inicio; }
    public LocalTime getFin() { return fin; }
    public long getHoras() { return horas; }
}
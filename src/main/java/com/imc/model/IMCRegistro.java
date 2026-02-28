package com.imc.model;

import java.util.Date;

public class IMCRegistro {

    private int idRegistro;
    private double peso;
    private double imc;
    private Date fecha;
    private int idUsuario;

    public IMCRegistro() {
    }

    public double calcularIMC(double peso, double estatura) {
        return peso / (estatura * estatura);
    }

    public int getIdRegistro() {
        return idRegistro;
    }

    public void setIdRegistro(int idRegistro) {
        this.idRegistro = idRegistro;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getImc() {
        return imc;
    }

    public void setImc(double imc) {
        this.imc = imc;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
}
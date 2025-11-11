package com.distribuida.beans;

import java.util.Date;

public class Factura {

    private int idFactura;
    private String numFactura;
    private Date fecha;
    private double TotalNeto;
    private double iva;
    private double total;

    private Cliente cliente;

    public Factura(String numFactura, int idFactura, Date fecha, double totalNeto, double iva, double total, Cliente cliente) {
        this.numFactura = numFactura;
        this.idFactura = idFactura;
        this.fecha = fecha;
        TotalNeto = totalNeto;
        this.iva = iva;
        this.total = total;
        this.cliente = cliente;
    }

    public String getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public int getIdFactura() {
        return idFactura;
    }

    public void setIdFactura(int idFactura) {
        this.idFactura = idFactura;
    }

    public double getTotalNeto() {
        return TotalNeto;
    }

    public void setTotalNeto(double totalNeto) {
        TotalNeto = totalNeto;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public double getIva() {
        return iva;
    }

    public void setIva(double iva) {
        this.iva = iva;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "Factura{" +
                "idFactura=" + idFactura +
                ", numFactura='" + numFactura + '\'' +
                ", fecha=" + fecha +
                ", TotalNeto=" + TotalNeto +
                ", iva=" + iva +
                ", total=" + total +
                ", cliente=" + cliente +
                '}';
    }

    public Factura() {

    }
}

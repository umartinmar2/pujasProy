package edu.masanz.da.pj.model;

import java.util.Objects;

public class Puja {

    private int idProducto;
    private String nombreProducto;
    private int idUsuario;
    private String nombreUsuario;
    private int precioPujado;


    public Puja() {
        this(0,"Producto",0,"Usuario",0);
    }

    public Puja(int idProducto, String nombreProducto, int idUsuario, String nombreUsuario, int precioPujado) {
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.precioPujado = precioPujado;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public int getPrecioPujado() {
        return precioPujado;
    }

    public void setPrecioPujado(int precioPujado) {
        this.precioPujado = precioPujado;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Puja puja = (Puja) o;
        return idProducto == puja.idProducto && idUsuario == puja.idUsuario && precioPujado == puja.precioPujado && Objects.equals(nombreProducto, puja.nombreProducto) && Objects.equals(nombreUsuario, puja.nombreUsuario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idProducto, nombreProducto, idUsuario, nombreUsuario, precioPujado);
    }

    @Override
    public String toString() {
        return "Puja" +
                 idProducto +
                ", nombreProducto='" + nombreProducto  +
                ", idUsuario=" + idUsuario +
                ", nombreUsuario='" + nombreUsuario +
                ", precioPujado=" + precioPujado;
    }
}

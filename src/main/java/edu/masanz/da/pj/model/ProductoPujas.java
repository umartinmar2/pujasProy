package edu.masanz.da.pj.model;

import java.util.ArrayList;
import java.util.List;

public class ProductoPujas {
    private Producto producto;
    private List<Puja> pujas;


    public ProductoPujas(Producto producto, List<Puja> pujas) {
        this.producto = new Producto();
        this.pujas = new ArrayList<>();
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public List<Puja> getPujas() {
        return pujas;
    }

    public void setPujas(List<Puja> pujas) {
        this.pujas = pujas;
    }

    @Override
    public String toString() {
        return "ProductoPujas{" +
                "producto=" + producto +
                ", pujas=" + pujas.size() +
                '}';
    }
}

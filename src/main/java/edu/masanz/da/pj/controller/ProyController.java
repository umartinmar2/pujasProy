package edu.masanz.da.pj.controller;

import edu.masanz.da.pj.model.Producto;
import edu.masanz.da.pj.model.ProductoPujas;
import edu.masanz.da.pj.model.Puja;
import io.javalin.http.Context;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class ProyController {
    public static void prueba(@NotNull Context context) {
        Map<String, Object> model = new HashMap<>();


        Producto producto1 = new Producto(1,"Boli bic");
        List <Puja> pujas1 = new ArrayList<>();
        pujas1.add(new Puja(1,"Boli bic",1,"Urko",30));
        pujas1.add(new Puja(1,"Boli bic",2,"Aritz",13));
        ProductoPujas productoPujas1 = new ProductoPujas();
        productoPujas1.setProducto(producto1);
        productoPujas1.setPujas(pujas1);

        Producto producto2 = new Producto(2,"Bicicleta");
        List <Puja> pujas2 = new ArrayList<>();
        pujas1.add(new Puja(2,"Bicicleta",1,"Urko",30));
        pujas1.add(new Puja(2,"Bicicleta",2,"Aritz",13));
        ProductoPujas productoPujas2 = new ProductoPujas();
        productoPujas1.setProducto(producto2);
        productoPujas1.setPujas(pujas2);

        List<ProductoPujas> productoPujasList = new ArrayList<>();
        productoPujasList.add(productoPujas1);
        productoPujasList.add(productoPujas2);

        model.put("productoPujasList", productoPujasList);

        context.render("templates/index.ftl", model);
    }
}

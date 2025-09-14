package Packages.ListCars;

import java.util.ArrayList;

public class mainCars {
    public static void main(String[] args) {

        ArrayList<Cars> listCars = new ArrayList<>();

        Cars Cars0 = new Cars("Toyota ", 2010, "Red");
        Cars Cars1 = new Cars("Uno ", 2012, "pink");
        Cars Cars2 = new Cars("Ferrari ", 2016, "Red");
        Cars Cars3 = new Cars("Ford ", 2020, "blue");

        listCars.add(Cars0);
        listCars.add(Cars1);
        listCars.add(Cars2);
        listCars.add(Cars3);

        System.out.println("\n Tamando da Lista:" + listCars.size());

        System.out.println("\n Lista de carros ");

        for (Cars cars : listCars){
            System.out.println("Modelo " + cars.getModel() + " Ano de modelo: " + cars.getYear() + " Cor " +cars.getColor() );

        }

        System.out.println("\n Lista de carros vermelhos");

        for (Cars cars : listCars){
            if (cars.getColor() == "Red"){
                System.out.println( "seu carro " +cars.getModel() + "e da cor " + cars.getColor() + " E minha cor favorita");
            }
        }
    }
}

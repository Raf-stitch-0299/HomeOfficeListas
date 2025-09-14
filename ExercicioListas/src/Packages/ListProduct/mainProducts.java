package Packages.ListProduct;

import java.util.ArrayList;

public class mainProducts {
    public static void main(String[] args) {

        ArrayList<Products> ListProducts = new ArrayList<>();

        Products product0 = new Products("mause", 10.00);
        Products product1 = new Products("Keyboard",   40.00);
        Products product2 = new Products("noteBook", 800.00);
        Products product3 = new Products("PC", 5000.00);

        ListProducts.add(product0);
        ListProducts.add(product1);
        ListProducts.add(product2);
        ListProducts.add(product3);

        Products moreExpensive = ListProducts.get(0);

        for (Products anyone : ListProducts){
            System.out.println("Products: " + anyone.getName() + " Value: R$ " + anyone.getValue());

            if (anyone.getValue() > moreExpensive.getValue()){
                moreExpensive = anyone;
            }
        }

        System.out.println("\n Produto mais caro: " + moreExpensive.getName() + " R$" + moreExpensive.getValue());


    }
}

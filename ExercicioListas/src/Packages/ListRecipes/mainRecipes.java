package Packages.ListRecipes;

import java.util.ArrayList;

public class mainRecipes {
    public static void main(String[] args) {

        ArrayList<Recipe> ListRecipes = new ArrayList<>();

        Recipe Recipe0 = new Recipe("Lazanha ", 130 );
        Recipe Recipe1 = new Recipe("pizza ", 60 );
        Recipe Recipe2 = new Recipe("miojo  ", 5 );
        Recipe Recipe3 = new Recipe("bolo ", 30 );
        Recipe Recipe4 = new Recipe("Torrada  ", 10 );

        ListRecipes.add(Recipe0);
        ListRecipes.add(Recipe1);
        ListRecipes.add(Recipe2);
        ListRecipes.add(Recipe3);
        ListRecipes.add(Recipe4);

        System.out.println("\n Tamanho da lista" + ListRecipes.size() );

        System.out.println("\n Lista de Receitas da Vovó ");
        for ( Recipe recipe : ListRecipes ){
            System.out.println("Nome da Receita " + recipe.getName() + " Tempo de preparo:" + recipe.getTime()+ " Minutos");
        }

        System.out.println("\n Receitas rapidas, prontas em menos de 30 Minutos ");
        for (Recipe recipe : ListRecipes){
            if (recipe.getTime() < 30){
                System.out.println(recipe.getName() + " _ " + recipe.getTime() + " :Minutos");
            }
        }

    }

}

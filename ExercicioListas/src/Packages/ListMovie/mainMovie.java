package Packages.ListMovie;

import java.util.ArrayList;

public class mainMovie {
    public static void main(String[] args) {

        ArrayList<Movie> ListMovie = new ArrayList<>();

        Movie Movie0 = new Movie("Planeta do Tesouro ", "Animação", 10.0);
        Movie Movie1 = new Movie("Universidade Monstro ", "Animação", 6.4);
        Movie Movie2 = new Movie("Gato de botas 2 ", "Animação", 10.0);
        Movie Movie3 = new Movie("kung fu panda 3", "Animação", 8.3);
        Movie Movie4 = new Movie("Como treinar seu dragão 2", "Animação", 9.3);

        ListMovie.add(Movie0);
        ListMovie.add(Movie1);
        ListMovie.add(Movie2);
        ListMovie.add(Movie3);
        ListMovie.add(Movie4);

        System.out.println("\n Tamanho da lista");

        System.out.println("\n Lista de Filmes ");
        for (Movie movie : ListMovie){
            System.out.println("Titulo " + movie.getTitle() + " Gênero " + movie.getGender() + " Nota:" + movie.getRating() );

        }

        System.out.println("\n Nota dada por mim acima de 8");
        for (Movie movie : ListMovie){
            if (movie.getRating() > 8.0){
                System.out.println(movie.getTitle() + " Possuia a nota de: " + movie.getRating());
            }
        }



    }
}

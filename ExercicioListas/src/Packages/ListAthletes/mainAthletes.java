package Packages.ListAthletes;

import java.util.ArrayList;

public class mainAthletes {
    public static void main(String[] args) {

        ArrayList<Athletes> ListAthletes = new ArrayList<>();

        Athletes Athlete0 = new Athletes("Dipper ", " xadrez ", 9.2);
        Athletes Athlete1 = new Athletes("Mabel ", " xadrez ", 6.6);
        Athletes Athlete2 = new Athletes("Stanley ", " xadrez ", 4.5);
        Athletes Athlete3 = new Athletes("Soos ", " xadrez ", 1.3);
        Athletes Athlete4 = new Athletes("Wendy ", " xadrez ", 8.2);
        Athletes Athlete5 = new Athletes("Stenford ", " xadrez ", 10.0);
        Athletes Athlete6 = new Athletes("Bill ", " xadrez ", 10.99);

        ListAthletes.add(Athlete0);
        ListAthletes.add(Athlete1);
        ListAthletes.add(Athlete2);
        ListAthletes.add(Athlete3);
        ListAthletes.add(Athlete4);
        ListAthletes.add(Athlete5);
        ListAthletes.add(Athlete6);

        //moreRating = List....get(0), esta dizendo que o maior rating começa olhando do 0

Athletes moreRating = ListAthletes.get(0);

for ( Athletes athletes : ListAthletes ){
    System.out.println("Nome " + athletes.getName() + "Esporte "+ athletes.getSport() + "Pontuação:" + athletes.getRating() );

    //pega um por um da lista e as compara, guardando a maior.
    if (athletes.getRating() > moreRating.getRating()){
        moreRating = athletes;
    }
}
        System.out.println("\n Você e um mestre do xadrez dimensional! " + moreRating.getName() + " espera ai, isso e trapaça!, essa pontuação ta alem da programada " + moreRating.getRating()  );


    }
}

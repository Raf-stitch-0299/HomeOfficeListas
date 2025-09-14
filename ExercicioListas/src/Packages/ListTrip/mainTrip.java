package Packages.ListTrip;

import java.util.ArrayList;

public class mainTrip {
    public static void main(String[] args) {

        ArrayList<Trip> ListTrip = new ArrayList<>();

        Trip Trip0 = new Trip("Paraiso das cachoeiras ", 10);
        Trip Trip1 = new Trip("Paris ", 3);
        Trip Trip2 = new Trip("Alemanha ", 7);
        Trip Trip3 = new Trip("Roma ", 6);
        Trip Trip4 = new Trip("Caribe ", 99);

        ListTrip.add(Trip0);
        ListTrip.add(Trip1);
        ListTrip.add(Trip2);
        ListTrip.add(Trip3);
        ListTrip.add(Trip4);

        System.out.println("\n Tamanho da lista " + ListTrip.size());

        System.out.println("\n Lista de viagens ");
        for (Trip trip : ListTrip){
            System.out.println("Destino da viagem " + trip.getDestinatiom() + " duração em dias:" +trip.getDurationInDays() );

            if (trip.getDurationInDays() > 7){
                System.out.println( "Promoção, desconto de 7% para " +trip.getDestinatiom() + " devido a durar mais que 7 dias "   );
            }

        }




    }
}

package Packages.Animal;

import java.util.ArrayList;

public class mainAnimal {
    public static void main(String[] args) {

        ArrayList<Animal> listAnimal = new ArrayList<>();

        Animal Animal0 = new Animal("Pedrita ", "Cachorro");
        Animal Animal1 = new Animal("Nick ", "Raposa");
        Animal Animal2 = new Animal("jade ", "passaro");
        Animal Animal3 = new Animal("Zoey ", "Gata");
        Animal Animal4 = new Animal("Judy ", "Coelho");
        Animal Animal5 = new Animal("Salen ", "Gato");



        listAnimal.add(Animal0);
        listAnimal.add(Animal1);
        listAnimal.add(Animal2);
        listAnimal.add(Animal3);
        listAnimal.add(Animal4);
        listAnimal.add(Animal5);

        System.out.println("\n tamanho da lista " + listAnimal.size());

        System.out.println("\n lista de animais para adoção ");
        for (Animal animal : listAnimal){
            System.out.println("Nome: " + animal.getName() + " Especie: " + animal.getSpecie());
        }

        System.out.println("\n Lista de gatos");
        for (Animal animal : listAnimal){
            if (animal.getSpecie() == "Gata"){
                System.out.println(animal.getName() + " é o nome da " + animal.getSpecie() + " Do programador desse codigo ;)"  );
            } if (animal.getSpecie() == "Gato"){
                System.out.println(animal.getName() + "Nome do " + animal.getSpecie() + " para adoção" );
            }
        }


    }
}

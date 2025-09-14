package Packages.ListStudents;

import Packages.ListBooks.Books;

import java.util.ArrayList;

public class mainStudents {
    public static void main(String[] args) {

        ArrayList<Students> listStudents = new ArrayList<>();

        Students Student0 = new Students("Jimmy hopikins ", 10.0);
        Students Student1 = new Students("Robert Gropell ", 7.0);
        Students Student2 = new Students("Kaleb Pinkmen ", 3.0);
        Students Student3 = new Students("Noah Glifchell ", 8.0);
        Students Student4 = new Students("Jon Chiken ", 4.0);

        listStudents.add(Student0);
        listStudents.add(Student1);
        listStudents.add(Student2);
        listStudents.add(Student3);
        listStudents.add(Student4);

        double soma = 0.0;
        double media = 0.0;

        System.out.println("\n Tamando da Lista:" + listStudents.size());

        System.out.println("Lista de Estudantes");
        for (Students students : listStudents){
            soma += students.getNote();
            media  = soma / listStudents.size();



            if (students.getNote() >= 7){
                System.out.println("Aprovado " + students.getName() + " Nota " + students.getNote());
            } else {
                System.out.println("Reprovado " + students.getName() + "Nota " + students.getNote() );
            }

        }

        System.out.println("\n A media da turma é " + media);




    }
}

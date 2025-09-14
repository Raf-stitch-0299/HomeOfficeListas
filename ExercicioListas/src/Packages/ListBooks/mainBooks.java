package Packages.ListBooks;

import java.util.ArrayList;

public class mainBooks {
    public static void main(String[] args) {

        ArrayList<Books> ListBooks = new ArrayList<>();

        Books books0 = new Books(" 1984 ", " George Orwell ", 1949);
        Books books1 = new Books(" Sense Life Vol:1 ", " Glitch Tellend ", 2025);
        Books books2 = new Books(" O Diario Perdido ", " Alex Hirsch ", 2020);
        Books books3 = new Books(" Harry Potter e as Relíquias da Morte ", " J. K. Rowling ", 2007);
        Books books4 = new Books(" O livro do Bill ", " Alex... Cipher ", 2024);
        Books books5 = new Books(" O livro do Bill Edição Limitada ", " Bill cipher ", 2025);

        ListBooks.add(books0);
        ListBooks.add(books1);
        ListBooks.add(books2);
        ListBooks.add(books3);
        ListBooks.add(books4);
        ListBooks.add(books5);

        System.out.println("\n Tamanho da Lista " + ListBooks.size());

        System.out.println("Lista de Livros");
       for (Books books : ListBooks){
           System.out.println("Titulo : " + books.getTitle() + "Autor" + books.getAuthor() + "Ano de Publicação :" + books.getYearOfPublication()  );
       }

        System.out.println("\n Livros lançados apos 2010:");
       for (Books books : ListBooks){
           if (books.getYearOfPublication() > 2010){
               System.out.println(books.getTitle() + "-" +  "(" + books.getYearOfPublication() + ")");
           }
       }




    }
}

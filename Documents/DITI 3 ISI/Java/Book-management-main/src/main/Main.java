package main;


import entities.Book;
import entities.Category;
import services.IBook;
import services.impl.BookImpl;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /* ICategory dao = new CategoryImpl();
        Category cat = dao.get(4);
        Scanner scan = new Scanner(System.in);
        System.out.println("Veuillez choisir un nom de categorie");
        cat.setName(scan.nextLine()); //saisir chaine de caractere
        cat.setState(false);
        dao.update(cat);
        dao.delete(6)
        for (Category category : dao.getAll()) {
            System.out.println(category);
        }*/

        IBook dao = new BookImpl();

        Book book = new Book();
        Scanner scan = new Scanner(System.in);

        System.out.println("Veuillez saisir le titre du livre :");
        book.setTitle(scan.nextLine());

        System.out.println("Veuillez saisir l’auteur du livre :");
        book.setAuthor(scan.nextLine());

        System.out.println("Veuillez saisir l’ISBN du livre :");
        book.setIsbn(scan.nextLine());

        System.out.println("Veuillez saisir le nombre de pages :");
        book.setCountPages(scan.nextInt());

        System.out.println("Veuillez saisir l’année de publication :");
        book.setPublicationYear(scan.nextInt());

        Category cat = new Category();
        cat.setId(1); // par exemple une catégorie existante
        book.setCategory(cat);

        dao.create(book);


        // Affichage de tous les livres
        for (Book b : dao.getAll()) {
            System.out.println(b);
        }
    }

}
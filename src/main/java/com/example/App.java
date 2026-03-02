package com.example;

import java.util.Scanner;

public class App 
{
    public static void main( String[] args )
    {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("1) Lisää kirja");
            System.out.println("2) Listaa kirjat");
            System.out.println("3) Lainaa fiktiokirja");
            System.out.println("4) Palauta fiktiokirja");
            System.out.println("0) Lopeta ohjelma");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:{
                    System.out.println("Minkä kirjan haluat lisätä kirjastoon? 1) Fiktiokirja, 2) Tietokirja");
                    int type = Integer.parseInt(scanner.nextLine());

                    System.out.println("Anna kirjan nimi:");
                    String title = scanner.nextLine();
                    System.out.println("Anna kirjailijan nimi:");
                    String author = scanner.nextLine();
                    System.out.println("Anna sivumäärä:");
                    int pages = Integer.parseInt(scanner.nextLine());
                    System.out.println("Anna kirjojen määrä:");
                    int copies = Integer.parseInt(scanner.nextLine());
                    
                    if (type == 1) {
                        library.addBook(new FictionBook(title, author, pages, copies));
                        System.out.println("Kirja lisätty kirjastoon!");
                    } else if (type == 2) {
                        library.addBook(new NonFictionBook(title, author, pages, copies));
                        System.out.println("Kirja lisätty kirjastoon!");
                    } else {
                        System.out.println("Virheellinen kirjatyyppi.");
                    }

                    break;
                }

                case 2: {
                    library.listBooks();
                    break;
                }
                case 3: {
                    System.out.print("Anna lainattavan kirjan nimi: ");
                    String title = scanner.nextLine();
                    boolean found = false;
                    for (Book book : library.getBooks()) {
                        if (book instanceof Borrowable && book.getTitle().equals(title)) {
                            ((Borrowable) book).borrow(title);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Kirjaa ei löytynyt tai sitä ei voi lainata.");
                    }
                    break;
                }

                case 4: {
                    System.out.print("Anna palautettavan kirjan nimi: ");
                    String title = scanner.nextLine();
                    boolean found = false;
                    for (Book book : library.getBooks()) {
                        if (book instanceof Borrowable && book.getTitle().equals(title)) {
                            ((Borrowable) book).returnBook(title);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Kirjaa ei löytynyt tai sitä ei voi palauttaa.");
                    }
                    break;
                }
                case 0: {
                    System.out.println("Kiitos ohjelman käytöstä.");
                    scanner.close();
                    return;
                }
                default:
                    System.out.println("Virheellinen valinta, yritä uudestaan.");
            }
        }    
    }
}

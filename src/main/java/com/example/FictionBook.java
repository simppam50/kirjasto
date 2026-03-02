package com.example;

public class FictionBook extends Book implements Borrowable {
    private int borrowed;


    public FictionBook(String title, String author, int pages, int copies) {
        super(title, author, pages, copies);
        this.borrowed = 0;
    }

    @Override
    public String categorize() {
        return "Fiktiokirja";
    }

    @Override
    public void borrow() {

        
            if (getCopies() > 0) {
                setCopies(getCopies() - 1);
                borrowed++;
                System.out.println("Kirja " + getTitle() + " on nyt lainattu.");
            } else {
                System.out.println("Kirjaa " + getTitle() + " ei enään ole lainattavissa!");
            }
        }


    @Override
    public void returnBook() {
        
            if (borrowed > 0) {
                setCopies(getCopies() + 1);
                borrowed--;
                System.out.println("Kirja " + getTitle() + " on palautettu.");
            } else {
                System.out.println("Kirjaa " + getTitle() + " ei ole lainassa.");
            }
        
    }

    public int getBorrowed() {
        return borrowed;
    }
}
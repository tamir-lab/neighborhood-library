package com.pluralsight;

import java.util.Scanner;

public class LibraryApp {
    public static Book[] books = new Book[40];

    public static int numBooks = 20;

    public static void main(String[] args) {


        books[0] = new Book(1, "9780140328721", "Matilda", false, "");
        books[1] = new Book(2, "9780747532743", "Harry Potter and the Philosopher's Stone", true, "Alice");
        books[2] = new Book(3, "9780618260300", "The Hobbit", false, "");
        books[3] = new Book(4, "9780553573404", "A Game of Thrones", true, "Bob");
        books[4] = new Book(5, "9780061120084", "To Kill a Mockingbird", false, "");
        books[5] = new Book(6, "9780451524935", "1984", false, "");
        books[6] = new Book(7, "9780316769488", "The Catcher in the Rye", true, "Charlie");
        books[7] = new Book(8, "9780743273565", "The Great Gatsby", false, "");
        books[8] = new Book(9, "9780142437209", "Moby Dick", false, "");
        books[9] = new Book(10, "9780141182803", "Animal Farm", true, "David");
        books[10] = new Book(11, "9780307277671", "The Road", false, "");
        books[11] = new Book(12, "9780140449136", "The Odyssey", false, "");
        books[12] = new Book(13, "9780140449266", "The Iliad", true, "Eve");
        books[13] = new Book(14, "9780140449181", "Crime and Punishment", false, "");
        books[14] = new Book(15, "9780143106296", "Pride and Prejudice", false, "");
        books[15] = new Book(16, "9780060850524", "Brave New World", true, "Frank");
        books[16] = new Book(17, "9780307474278", "The Kite Runner", false, "");
        books[17] = new Book(18, "9780374528379", "Beloved", false, "");
        books[18] = new Book(19, "9780544003415", "The Lord of the Rings", true, "Grace");
        books[19] = new Book(20, "9780062315007", "Sapiens: A Brief History of Humankind", false, "");

        Scanner scanner = new Scanner(System.in);
        boolean isDone = false;

        while (!isDone) {
            System.out.println("============================");
            System.out.println("Welcome to the library!");
            System.out.println("1.Show Available Books");
            System.out.println("2.Show Checked Out Books");
            System.out.println("3.Exit");
            System.out.println("============================");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1 -> {
                    showAvailableBooks();
                    System.out.println("============================");
                    System.out.println("1.Select a book");
                    System.out.println("2.Home Screen");
                    System.out.println("============================");
                    choice = scanner.nextInt();
                    if(choice == 1) {
                        System.out.println("Enter the ID of the book:");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        if(books[id-1].isCheckOut()){
                            System.out.println("It's unavailable");
                        } else {
                            System.out.println("Enter your name:");
                            String name = scanner.nextLine();
                            books[id-1].checkOut(name);
                            System.out.println("You got checked out:" + books[id-1].displayAvailable() );
                        }
                    } else if (choice == 2) { continue;
                    } else {
                        System.out.println("Invalid option");
                    }

                }
                case 2 -> {
                    showCheckedOutBooks();
                    System.out.println("============================");
                    System.out.println("C - to Check In a book");
                    System.out.println("X - to go back to the home screen");
                    String checkOption = scanner.nextLine();
                    if(checkOption.equalsIgnoreCase("c")){
                        System.out.println("Enter ID:");
                        int id = scanner.nextInt();
                        if(!books[id-1].isCheckOut()){
                            System.out.println("It's already checked in");
                        } else {
                            books[id-1].CheckIn();
                            System.out.println("You checked in:" + books[id-1].displayAvailable());
                        }
                    } else if (checkOption.equalsIgnoreCase("x") ) {
                        continue;
                    }
                    else {
                        System.out.println("Invalid option");
                    }
                }
                case 3 -> isDone = true;
                default -> System.out.println("Invalid option");

        }
    }
        System.out.println("Thank you for using neighborhood library!");
    }

    private static void showCheckedOutBooks() {
        System.out.println("============================");
        for (int i = 0; i < numBooks; i++) {

            if (books[i].isCheckOut()) {
                System.out.println(books[i].displayUnavailable());
            }
        }
        System.out.println("============================");
    }

    private static void showAvailableBooks() {
        System.out.println("============================");
        for (int i = 0; i < numBooks; i++) {
            if (!books[i].isCheckOut()) {
                System.out.println(books[i].displayAvailable());
            }
        }
        System.out.println("============================");
    }
    }


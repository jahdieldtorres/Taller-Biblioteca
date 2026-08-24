/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.taller0.biblioteca.git;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Loan> loans = new ArrayList<>();
    static ArrayList<Book> books = new ArrayList<>();
    static ArrayList<Client> clients = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Menu   (Phase 8)
    }

static void createClient() {
    System.out.print("ID: ");
    String id = sc.nextLine();
    System.out.print("Name: ");
    String name = sc.nextLine();
    System.out.print("Phone: ");
    String phone = sc.nextLine();
    System.out.print("Email: ");
    String email = sc.nextLine();
    clients.add(new Client(id, name, phone, email));
    System.out.println("Client created successfully.");
    }

static void listClients() {
    if (clients.isEmpty()) {
        System.out.println("No clients registered.");
        return;
    }
    for (Client c : clients) {
        System.out.println(c);
    }
}

static Client findClient(String id) {
    for (Client c : clients) {
        if (c.getId().equals(id)) return c;
    }
    return null;
}
static void updateClient() {
    System.out.print("ID of client to update: ");
    String id = sc.nextLine();
    Client c = findClient(id);
    if (c == null) {
        System.out.println("Client not found.");
        return;
    }
    System.out.print("New name: ");
    c.setName(sc.nextLine());
    System.out.print("New phone: ");
    c.setPhone(sc.nextLine());
    System.out.print("New email: ");
    c.setEmail(sc.nextLine());
    System.out.println("Client updated.");
}

static void deleteClient() {
    System.out.print("ID of client to delete: ");
    String id = sc.nextLine();
    Client c = findClient(id);
    if (c == null) {
        System.out.println("Client not found.");
        return;
    }
    clients.remove(c);
    System.out.println("Client deleted.");
}public static void createBook() {
    System.out.println("--- Create Book ---");
    System.out.print("Code: ");
    String code = sc.nextLine();
    System.out.print("Title: ");
    String title = sc.nextLine();
    System.out.print("Publication year: ");
    int year = Integer.parseInt(sc.nextLine());
    System.out.print("Author: ");
    String author = sc.nextLine();

    Book book = new Book(code, title, year, author);
    books.add(book);
    System.out.println("Book created successfully.");
}
public static void listBooks() {
    System.out.println("--- Book List ---");
    if (books.isEmpty()) {
        System.out.println("No books registered.");
        return;
    }
    for (Book b : books) {
        System.out.println(b);
    }
}
public static Book searchBook(String code) {
    for (Book b : books) {
        if (b.getCode().equals(code)) {
            return b;
        }
    }
    return null;
}
public static void updateBook() {
    System.out.print("Enter the code of the book to update: ");
    String code = sc.nextLine();
    Book book = searchBook(code);

    if (book == null) {
        System.out.println("Book not found.");
        return;
    }

    System.out.print("New title: ");
    book.setTitle(sc.nextLine());
    System.out.print("New publication year: ");
    book.setPublicationYear(Integer.parseInt(sc.nextLine()));
    System.out.print("New author: ");
    book.setAuthor(sc.nextLine());

    System.out.println("Book updated successfully.");
}
public static void deleteBook() {
    System.out.print("Enter the code of the book to delete: ");
    String code = sc.nextLine();
    Book book = searchBook(code);

    if (book == null) {
        System.out.println("Book not found.");
        return;
    }

    books.remove(book);
    System.out.println("Book deleted successfully.");
}
public static void createLoan() {
    System.out.println("--- Register Loan ---");
    System.out.print("Loan ID: ");
    String loanId = sc.nextLine();
    System.out.print("Client ID: ");
    String clientId = sc.nextLine();
    System.out.print("Book code: ");
    String bookCode = sc.nextLine();

    Client client = findClient(clientId);
    Book book = searchBook(bookCode);

    if (client == null) {
        System.out.println("Client not found.");
        return;
    }
    if (book == null) {
        System.out.println("Book not found.");
        return;
    }
    if (!book.isAvailable()) {
        System.out.println("Book is not available.");
        return;
    }

    Loan loan = new Loan(loanId, client, book, LocalDate.now());
    loans.add(loan);
    book.setAvailable(false);
    System.out.println("Loan registered successfully.");
}
public static void returnLoan() {
    System.out.print("Enter loan ID to return: ");
    String loanId = sc.nextLine();

    for (Loan loan : loans) {
        if (loan.getLoanId().equals(loanId) && loan.getStatus().equals("ACTIVE")) {
            loan.setStatus("RETURNED");
            loan.getBook().setAvailable(true);
            System.out.println("Book returned successfully.");
            return;
        }
    }
    System.out.println("Active loan not found.");
}
public static void listLoans() {
    System.out.println("--- Loan List ---");
    if (loans.isEmpty()) {
        System.out.println("No loans registered.");
        return;
    }
    for (Loan l : loans) {
        System.out.println(l);
    }
}
}
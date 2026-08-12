/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.taller0.biblioteca.git;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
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

}
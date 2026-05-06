package com.pluralsight.ui;

import com.pluralsight.entities.Card;
import com.pluralsight.entities.Deck;
import com.pluralsight.entities.Hand;

public class AppCLI {


    public void start(){
        displayWelcome();

        int numberOfPlayers = Console.promptForInt("How many players?");

        String[] playerNames = new String[numberOfPlayers];

        //for each player prompt for name.
        for(int i = 0; i < playerNames.length ; i++){
            playerNames[i] = Console.promptForString("What is the name of player " + (i + 1) + ": ");
        }

//        for(String player : playerNames){
//            System.out.println(player);
//        }

        Deck deck = new Deck();
        deck.shuffle();

        Hand[] hands = new Hand[numberOfPlayers];

        for(int i = 0; i < playerNames.length ; i++){
            hands[i] = new Hand();
            Card c1 = deck.dealFrom();
            Card c2 = deck.dealFrom();
            hands[i].dealInto(c1);
            hands[i].dealInto(c2);
            System.out.println(playerNames[i]);
            c1.flip();
            System.out.println(c1.getSuit());
            System.out.println(c1.getValue());
            c1.flip();
            c2.flip();
            System.out.println(c2.getSuit());
            System.out.println(c2.getValue());
            c2.flip();
        }

        for(int i = 0; i < playerNames.length ; i++){
            System.out.printf("%s has %d points in their hand.\n", playerNames[i], hands[i].getValue());
        }

    }

    public  void displayWelcome(){
        System.out.println("Welcome!");
    }


}

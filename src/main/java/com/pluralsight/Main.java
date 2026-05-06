package com.pluralsight;

public class Main {
    public static void main(){
        Deck d = new Deck();
        d.shuffle();

        Card c1 = d.dealFrom();
        Card c2 = d.dealFrom();
          //  Card c = new Card("Hearts", "J");

            c1.flip();
        System.out.println(c1.getPointValue());
        System.out.println(c1.getSuit());
        System.out.println(c1.getValue());

        System.out.println("--------------------------");

        c2.flip();
        System.out.println(c2.getPointValue());
        System.out.println(c2.getSuit());
        System.out.println(c2.getValue());

        System.out.println("-------------------");

        Hand h = new Hand();

        h.dealInto(c1);
        h.dealInto(c2);

        System.out.println(h.getValue());
    }
}

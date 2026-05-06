package com.pluralsight.entities;

import java.util.ArrayList;

public class Hand {
    private ArrayList<Card> cards = new ArrayList<>();

    public void dealInto(Card card){
        cards.add(card);
    }

    public int getSize(){
        return cards.size();
    }

    public int getValue(){
        int value = 0;

        for(Card card: cards){
            if(card.isFaceUp()){
                value += card.getPointValue();
            }else{
                card.flip(); // turn the card over to see the value
                value += card.getPointValue();
                card.flip(); // hide the card again
            }

        }

        return value;
    }

}

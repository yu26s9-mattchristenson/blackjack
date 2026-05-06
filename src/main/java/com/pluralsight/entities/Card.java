package com.pluralsight.entities;

public class Card {
    private String suit;
    private String value;
    private boolean faceUp;


    public Card(String suit, String value) {
        this.suit = suit;
        this.value = value;
    }

    public String getSuit() {
        if(isFaceUp()){
            return suit;
        }
        else{
            return "#";
        }

    }

    public String getValue() {
        if(isFaceUp()){
            return value;
        }
        else{
            return "#";
        }
    }

    public boolean isFaceUp() {
        return faceUp;
    }

//    public int getPointValue(){
//        if(isFaceUp()){
//            switch (this.value){
//                case "A": return 11;
//                case "J", "Q", "K": return 10;
//                default: return Integer.parseInt(this.value);
//            }
//        }
//        else{
//            return 0;
//        }
//    }


    public int getPointValue(){
        if(isFaceUp()){
            return switch (this.value) {
                case "A" -> 11;
                case "J", "Q", "K" -> 10;
                default -> Integer.parseInt(this.value);
            };
        }
        else{
            return 0;
        }
    }

    public boolean flip(){
        return (faceUp = !faceUp);
    }

}

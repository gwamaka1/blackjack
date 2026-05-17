import java.util.ArrayList;

public class Card {
    private String suit;
    private String value;
    private boolean isFaceup;


    public Card(String suit, String value){
        this.suit =suit;
        this.value =value;
        this.isFaceup = false;
    }
    public int getPointValue(){

    }

    public String getSuit() {
        if(this.isFaceup){
            return this.suit;
        }
        else{
            return "#";
        }
    }

    public boolean isFaceup() {
        return isFaceup;
    }

    public String getValue() {
        return value;
    }
    public void flip(){
        isFaceup =!isFaceup;
    }
}

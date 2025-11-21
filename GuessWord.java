/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.guessword;

/**
 *
 * @author jpnelson
 */
import java.util.*;
public class GuessWord {

    public static void main(String[] args) {
        String theWord = "";
        TheGame theGame = new TheGame();
        theGame.runGame();
    }
}

class TheGame{
    public final int guesses = 10;
    TheDictionary dict = new TheDictionary();
    //thisWord created once for each new TheGame object
    String thisWord = dict.getWord();
    
    public void runGame(){
        System.out.println(thisWord);
        for(int i =0; i < thisWord.length(); i++){
            System.out.print("_");
        }
        System.out.println(" (" + thisWord.length() + ")");
    }
    public String getTheWord(){
        return thisWord;
    }
    
}

class TheDictionary{
    private ArrayList<String> words = new ArrayList<String>();
    //empty creator fills the words list
    public TheDictionary(){
        words.add("Somnabulism");
        words.add("Cranial");
        words.add("Gracious");
        words.add("Unconstitutional");
        words.add("Hypothetically");
        words.add("Surreptitious");
        words.add("Misunderstand");
        words.add("Hydrochlorofluorocarbons");
        words.add("Subcompartmentalization");
        words.add("Counterrevolutionaries");
        words.add("Deinstitutionalization");
        words.add("Compartmentalization");
        words.add("Interdisciplinary");
        words.add("Uncharacteristically");
        words.add("Incomprehensible");        
    }
    public String getWord(){
        Random rand = new Random();
        int i = rand.nextInt(words.size());
        String strWord = words.get(i);
        return strWord;
    }
    
}

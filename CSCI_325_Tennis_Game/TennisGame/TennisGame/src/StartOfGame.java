/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author joshs
 */

import java.util.Random;
import java.util.Scanner;

public class StartOfGame {
    private enum Coin {
        Heads, Tails
    };

    private int difficulty;
    private String coinToss;
    private String player1;
    private String player2;
    private boolean player1Serve = true;
    
    public StartOfGame(int diff, char coinT, String p1, String p2) {
        difficulty = diff;
        coinToss = coinT;
        player1 = p1;
        player2 = p2;
    }
    
    public void decideServer(){
        System.out.println("------------Welcome to the Tennis Game Simmulator!----------");
        
        System.out.println("Player 1 will start the coin toss: Type h for heads and t for tails: ");
        Scanner scnr = new Scanner(System.in);
        Coin guess;
        
        while(true) {
            String choice = scnr.nextLine();
            
            if (choice.equalsIgnoreCase("h"))
            {
                guess = Coin.Heads;
            }
            else if (choice.equalsIgnoreCase("t"))
            {
                guess = Coin.Tails;
            }
            else 
            {
                System.out.println("Wrong Choice! Try again.");
                continue;
            }
            
            Coin toss = tossCoin();
            if (guess == toss)
            {
                System.out.println("Player 1 wins the toss and gets to serve first.");
            }
            else
            {
                System.out.println("Player 2 wins the toss and gets to serve first.");
                player1Serve = false;
            }
            break;
        }
    }
    
    private Coin tossCoin(){
       Random r = new Random();
       int i = r.nextInt(2);
       
       if (i == 0) {
           return Coin.Heads;
       }
       else {
           return Coin.Tails;
       }
    }
    
    public boolean serve(){
        Scanner scnr = new Scanner(System.in);
        int serveDifficulty;
        double rand = 0.0;
        boolean correctDiff;
        boolean retVal = true;
        
        System.out.println("Choose your the difficulty for your serve:");
        
        do {
            System.out.println("Enter 1, 2, 3 with 3 being the hardest serve");
            serveDifficulty = scnr.nextInt();
            
            if (serveDifficulty == 3){
                if(rand < 50){
                retVal = false;
            }
        }
            else if (serveDifficulty == 2){
                if(rand < 20){
                    retVal = false;
                }
            }
            else if (serveDifficulty == 1){
                if (rand < 10){
                    retVal = false;
                }
            }
            else{
                correctDiff = false;
            }
        }while (correctDiff = false);
        
        if (player1Serve) {
            System.out.println("Player 1 is now serving.");
        }
        else{
            System.out.println("Player 2 is now serving.");
        }
        
        return retVal;
    }
    
    public void setDifficulty(int serveDifficulty) {
        difficulty = serveDifficulty;
    }
    
    public int getDifficulty() {
        return difficulty;
    }
    
    public void setPlayer1Name(String player1Name) {
        player1 = player1Name;
    }
    
    public String getPlayer1Name() {
        return player1;
    }
    
    public void setPlayer2Name(String player2Name) {
        player2 = player2Name;
    }
    
    public String getPlayer2Name() {
        return player2;
    }
    
    public boolean server() {
        return player1Serve;
    }
             
}

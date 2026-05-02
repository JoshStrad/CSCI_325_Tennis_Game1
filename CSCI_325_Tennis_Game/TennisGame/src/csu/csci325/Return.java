/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package csu.csci325;

import java.util.Scanner;

/**
 *
 * @author weddi
 */
public class Return {
    private int serveDifficulty;
    private boolean inBounds;
    
    public Return(){
        // serveDifficulty = getDifficulty;
        inBounds = true;
    }
    
    public boolean returnServe(){
        Scanner scan = new Scanner(System.in);
        double randNum = Math.random() * 100;
                
        if(serveDifficulty == 3){
            if(randNum < 50){
                inBounds = false;
            }
        }
        else if(serveDifficulty == 2){
            if(randNum < 20){
                inBounds = false;
            }
        }
        else if(serveDifficulty == 1){
            if(randNum < 10){
                inBounds = false;
            }
        }
        else{
            inBounds = true;
        }
        
        return inBounds;
    }
    
    public int returnHit(){
        Scanner scnr = new Scanner(System.in);
        int hitBack = 0;
        double randNum = 0.0;
        boolean valid = true;
        int playerNum = 0;
        int scoringPlayer = 0;
                
        do{
            System.out.println("How hard would you like to return the hit?");
            System.out.println("Enter 1, 2, or 3 with 3 being the hardest return");
            hitBack = scnr.nextInt();
            
            randNum = Math.random() * 100;
            
            if(hitBack == 3){
                if(randNum < 50){
                    inBounds = false;
                    System.out.println("Out of bounds!");
                }
            }
            else if(hitBack == 2){
                if(randNum < 20){
                    inBounds = false;
                    System.out.println("Out of bounds!");
                }
            }
            else if(hitBack == 1){
                if(randNum < 10){
                    inBounds = false;
                    System.out.println("Out of bounds!");
                }
            }
            else{
                valid = false;
                System.out.println("Not valid.");
            }
            ++playerNum;
        } while(valid = false);
        
        if(inBounds == true){
            if(hitBack == 3){
                randNum *= .65;
            }
            else if(hitBack == 2){
                randNum *= .825;
            }
            else{
                randNum *= .99;
            }
            returnHit();
        }
        else{
            if(playerNum % 2 == 0){
                // player who served
                // System.out.println("Player x failed to hit the ball in bounds");
                // System.out.println("Player x is awarded a point");
                // if player serving is p1, then scoringPlayer = 1
            }
            else{
                // player who didn't serve
                // System.out.println("Player x failed to hit the ball in bounds");
                // System.out.println("Player x is awarded a point");
                // if player serving is p1, then scoringPlayer = 2
            }
        }
        
        return scoringPlayer;
    }
}
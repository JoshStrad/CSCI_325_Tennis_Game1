/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package csu.csci325;

/**
 *
 * @author weddi
 */
public class ScoreBoard {
    private int player1Score;
    private int player2Score;
    private int player1Total;
    private int player2Total;
    
    public ScoreBoard(){
        player1Score = 0;
        player2Score = 0;
        player1Total = 0;
        player2Total = 0;
    }
       
    public void printScoreBoard(){
        String player1Print = "";
        String player2Print = "";
        
        Return ret = new Return();
        
        if(ret.returnHit() == 1){
            ++player1Score;
        }
        else{
            ++player2Score;
        }
        
        if(player1Score == 60){
            ++player1Total;
        }
        
        if(player2Score == 60){
            ++player2Total;
        }
        
        if(player1Score == 1){
            player1Print = "15";
        } else if(player1Score == 2){
            player1Print = "30";
        } else if(player1Score == 3){
            player1Print = "40";
        } else{
            player1Print = "Love";
        }
        
        if(player2Score == 1){
            player2Print = "15";
        } else if(player2Score == 2){
            player2Print = "30";
        } else if(player2Score == 3){
            player2Print = "40";
        } else{
            player2Print = "Love";
        }
        
        System.out.print("----------------------------------------\n" +
        "                  Player 1    Player 2\n" +
        "      Score        " + player1Print + "           " + player2Print + "\n" +
        "      Sets Won       " + player1Total + "           " + player2Total + "\n" +
        "----------------------------------------");
    }
}

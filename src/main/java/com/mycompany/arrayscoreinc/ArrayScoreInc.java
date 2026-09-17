/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arrayscoreinc;

//prog adding 3 to all elemets of the array

public class ArrayScoreInc {

    public static void main(String[] args) {
       int[] scoreArray = {2 , 14 ,35 , 67 ,85};
       final int INCREASE = 3;
        for (int i = 0; i < 5; i++) {
            scoreArray[i] += INCREASE;
        }
        
          for (int i = 0; i < 5; i++) {
            System.out.println( scoreArray[i]);
        }
        
      /*    for(int val : scoreArray){
              System.out.println(scoreArray[val]);
          }*/
          
          
    }
}

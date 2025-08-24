/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana10arreglos3;

/**
 *
 * @author jairo
 */
public class Semana10arreglos3 {

    public static void main(String[] args) {
      int[][] matriz = { 
        {1, 2, 3}, 
        {4, 5, 6}, 
        {7, 8, 9} 
      };
      matriz[0][2]=128;
      matriz[2][1]=215;
      for (int x = 0; x < matriz.length; x++) { 
      for (int y = 0; y < matriz[x].length; y++) { 
      System.out.print(matriz[x][y] + (y == matriz[x].length - 1 ? "" : " ")); 
      } 
      System.out.println(); 
      }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.question1;

/**
 *
 * @author Student
 */


public class Question1 {

    public static void main(String[] args) {
        
                
       System.out.println("Garden service report-2026");
       
       String[] months = {"JAN","FEB","MAR","APR","MAY","JUN"};
       int[][] customers = {
           {90},
           {15},
           {50},
           {25},
           {55},
           {91},
                  };
       int total = 0;
       for (int i = 0; i < months.length; i++) {
           System.out.println(months[i]+ ": " + customers[i][0]);
           total = total + customers[i][0];
           double average = (double) total/ months.length;
           System.out.println("AVERAGE CUSTOMERS: " + average);
           
           int highest = customers[0][0];
           String hightestMonth = months[0];
              if (customers[i][0] > highest)
              {
                   highest = customers[i][0];
                   Highestmonth = months[i];
                   
               } 
           }
       System.out.println("HIGHEST CUSTOMER BY MONTHS: " + highestMonth);
       System.out.println("NUMBER OF CUSTOMERS: " + highest);
    }
}

               
               
               
               
   
    
           
                             
       
               
 
        
        
        
        
            


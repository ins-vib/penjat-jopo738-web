/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.yourcompany.jocpenjat2;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author jpome
 */
public class Jocpenjat2 {

    public static void main(String[] args){
        
       Scanner teclat=new Scanner (System.in);
       String paraula;
       char lletrausuari;
       char[] estat;
       int errors=0;
       boolean continuar=true;
       paraula=obtenirParaula();
       estat=inicialitzarEstat(paraula);


       while(errors<7&&continuar){
        System.out.println("PARAULA:");
        mostrarEstat(estat);
        System.out.println();
        mostrarNinot(errors);
        lletrausuari=demanarLletra();
        if(actualitzarEstat(estat, paraula, lletrausuari)==true){
            System.out.println("molt be has acertat");
        }else{
            System.out.println("has fallat");
            errors++;
        }
        if(paraulaCompletada(estat)==true){
            System.out.println("HAS GUANYAT!!!!");
            
            continuar=false;
        }
        
       }
       if(errors==7){
System.out.println("HAS PERDUT (MÀXIM D'ERRORS)");
       }
       

    }
    



    public static String obtenirParaula(){
        String[] PARAULES = {
    "hola","cadira","tisores","riu","fotografia","escala",
    "llibre","ordinador","ratoli","armari","pati","programa","columna"
};
    Random generadorAleatoris = new Random();
        
        int numeroparaula = generadorAleatoris.nextInt(0,PARAULES.length);
        
        return PARAULES[numeroparaula];
    }

    public static void mostrarNinot(int errors){
        String[] DIBUIXOS = {
    """
       +---+
           |
           |
           |
          ===
    """,
    """
       +---+
       O   |
           |
           |
          ===
    """,
    """
       +---+
       O   |
       |   |
           |
          ===
    """,
    """
       +---+
       O   |
      /|   |
           |
          ===
    """,
    """
       +---+
       O   |
      /|\\  |
           |
          ===
    """,
    """
       +---+
       O   |
      /|\\  |
      /    |
          ===
    """,
    """
       +---+
       O   |
      /|\\  |
      / \\  |
          ===
    """
};
        
            System.out.println(DIBUIXOS[errors]);
        
    }

    public static char demanarLletra(){
        Scanner teclat=new Scanner (System.in);
        char lletra;
        do { 
            System.out.println("entra una lletra: ");
            lletra=teclat.next().charAt(0);
        } while (lletra<'a'||lletra>'z');
        return lletra;
    }

    public static char[] inicialitzarEstat(String paraula){
        char[]guions=new char[paraula.length()];
        
            for(int j=0; j<guions.length;j++){
                guions[j]='_';
            }
            
        
        return guions;
    }

    public static boolean actualitzarEstat(char[] estat, String paraula, char lletra){
       boolean continuar=false;
           
           for(int i=0; i<paraula.length();i++){
            if(paraula.charAt(i) == lletra){
                estat[i]=lletra;
               continuar=true;
            }
           }
           return continuar;
       
    }

    public static void mostrarEstat(char[] estat){
        for(char elements:estat){
            System.out.print(elements+"  ");
        }
    }

    public static boolean paraulaCompletada(char[] estat){
        boolean continuar=true;
        for(int i=0; i<estat.length;i++){
            if(estat[i]=='_'){
                return false;
            }
        }
        return continuar;
    }

    
}

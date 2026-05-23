/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiposprimitivo;

import java.util.Scanner;

/**
 *
 * @author Samuel
 */
public class TiposPrimitivo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scan  = new Scanner(System.in);

        System.out.print("Digite o nome do aluno: ");
        String nome = scan.nextLine();

        System.out.print("Digite a nota do aluno: ");
        float nota = scan.nextFloat();   

        System.out.format("A nota de %s é %.1f \n", nome, nota);
    }
}

       
        
 

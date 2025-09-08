/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.itson.poo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author 3430
 */
public class ED_Conceptos_POO {

    public static void main(String[] args) {
        /*Integer a = 10;
        Integer b = a;
        System.out.println("Valor de a: " + a + " Valor de b: " + b);
        
        //Que pasa si le cambio el valor a = 12;
        //a = 12;
        //System.out.println("Valor de a: " + a + " Valor de b: " + b);
        
        //Que pasa si le cambio el valor b = 12
        b = 12;
        System.out.println("Valor de a: " + a + " Valor de b: " + b);*/
        
        
        //Que pasa si genero una clase
        /*CajaEntero a = new CajaEntero(10);
        System.out.println("Valor de a:" + a.getValor());
        CajaEntero b = a;
        System.out.println("Valor de a:" + a.getValor() + " Valor de b:" + b.getValor());
        b.setValor(12);
        System.out.println("Valor de a:" + a.getValor() + " Valor de b:" + b.getValor());
        a.setValor(99);
        System.out.println("Valor de a:" + a.getValor() + " Valor de b:" + b.getValor());*/
        
        TipoIdentificacion<Integer> ine = new TipoIdentificacion<Integer>();
        ine.setIdentificacion(1232546726);
        
        TipoIdentificacion<String> celular = new TipoIdentificacion<String>();
        celular.setIdentificacion("6221002760");
        
        List<String> alumnos = new ArrayList<String>();
        alumnos.add("Julio");
        
        
    }
}

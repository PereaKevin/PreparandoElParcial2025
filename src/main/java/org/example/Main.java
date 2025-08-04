package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        //Deseamos construir un programa por consola
        //que permita la gestion de pedidos
        //de una plataforma

        //Un pedido tiene:
        //1. ID
        //2. Fecha
        //3. Lista de productos
        //4. Dirección de envio
        //5. Nombre del cliente de envio
        //6. Nombre del resturante

        //Necesitamos contruir un MENU
        //1. Crear pedidos
        //2. Ver pedido
        //3. Eliminar pedido
        //4. SALIR


        //ENTRADAS DEL PROBLEMA
        Scanner leerDato=new Scanner(System.in);
        Integer controlDelCiclo=100;

        while(controlDelCiclo != 4){

            System.out.println("Spreciado usuario, digita una opción:");
            controlDelCiclo=leerDato.nextInt();

            if (controlDelCiclo==1){
                System.out.println("Estoy registrando un pedido");
            } else if (controlDelCiclo==2) {
                System.out.println("Estoy consultando un pedido");
            } else if (controlDelCiclo==3) {
                System.out.println("Estamos eliminado un pedido");
            }else {
                System.out.println("Revise");
            }

        }




    }
}
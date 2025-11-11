package com.distribuida.principal;

import com.distribuida.beans.Cliente;

public class ClientePrincipal {

    public static void  main(String[] args){

        Cliente cliente = new Cliente(1, "1722702790", "Juan", "Taipe", "Av. por ahi", "0999040636", "jkmt967@gmail.com");


        System.out.println(cliente.toString());

    }

}

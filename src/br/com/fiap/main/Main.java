package br.com.fiap.main;

import br.com.fiap.model.Caminhao;
import br.com.fiap.model.Moto;
import br.com.fiap.model.Pacote;
import br.com.fiap.model.Transporte;

public class Main {
    public static void main(String [] args){
        Caminhao caminhao1 =  new Caminhao("ABC1234", 500.0, 2);
        Moto  moto1 = new Moto("EFG5678", 25, true);

        Pacote pacote1 = new Pacote("12", 10.5);
        Pacote pacote2 =new Pacote("ABC", 20);

        System.out.println(pacote1.getStatus());
        System.out.println("#########################");
        Transporte transporte1 = new Transporte(pacote1, caminhao1);
        Transporte transporte2 = new Transporte(pacote2, moto1);
        transporte1.trajetoria();
        System.out.println("\n#########################");
        transporte2.trajetoria();
        System.out.println("\n#########################");
        pacote1.mudaStatus();
        System.out.println(pacote1.getStatus());
    }
}

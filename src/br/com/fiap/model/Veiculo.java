package br.com.fiap.model;

public class Veiculo {
    private String placa;
    private double capacidadeEmKg;

    public Veiculo(String placa, double capacidadeEmKg) {
        if(placa.trim().equals("") || placa.length()!=7){ //deixa nulo se não tiver preenchido ou tiver carcacteres diferentes do ideal
            this.placa = null;
        }else{
            this.placa = placa;
        }
        this.setCapacidadeEmKg(capacidadeEmKg);
    }

    public String getPlaca() {
        return placa;
    }

    public double getCapacidadeEmKg() {
        return capacidadeEmKg;
    }

    private void setCapacidadeEmKg(double capacidadeEmKg) {
        if(capacidadeEmKg<0){ //impede de possuir capacidade negativa mas deixa em 0 pois é possível que o veículo não consiga levar nada
            System.out.println("Não é possível ter capacidade zero ou negativa!");
            this.capacidadeEmKg = 0;
            return;
        }
        this.capacidadeEmKg = capacidadeEmKg;
    }

    public boolean validacaoDeCorrida(){ //valida a corrida para que ao fazer a validação final não seja possível prosseguir sem a placa.
        if(this.placa == null){
            System.out.println("Impossível fazer a entrega pois a placa está vazia!");
            return false;
        }
        return true;
    }
}

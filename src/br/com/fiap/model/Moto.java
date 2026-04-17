package br.com.fiap.model;

public class Moto extends Veiculo{
    private boolean hasBau;

    public Moto(String placa, double capacidadeEmKg, boolean hasBau){
        super(placa, capacidadeEmKg);
        this.hasBau = hasBau;
    }

    @Override
    public boolean validacaoDeCorrida() {
        if(this.getPlaca() == null || !hasBau){ //verifica se a placa está vazia e se a moto não tem baú, pois sem baú não é possível entregar.
            System.out.println("Impossível fazer a entrega!");
            return false;
        }
        return true;
    }
}

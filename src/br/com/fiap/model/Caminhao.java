package br.com.fiap.model;

public class Caminhao extends Veiculo{
    private int quantidadeDeEixos;

    public Caminhao(String placa, double capacidadeEmKg, int quantidadeDeEixos){
        super(placa, capacidadeEmKg);
        this.setQuantidadeDeEixos(quantidadeDeEixos);
    }

    private void setQuantidadeDeEixos(int quantidadeDeEixos) {
        if(quantidadeDeEixos<=1){
            System.out.println("Impossível ter 1 ou menos eixos!");
            this.quantidadeDeEixos = 2;//define como 2 por ser o menor valor possível para esse atributo.
            return;
        }
        this.quantidadeDeEixos = quantidadeDeEixos;
    }

    public int getQuantidadeDeEixos() {
        return quantidadeDeEixos;
    }
}

package br.com.fiap.model;

public class Transporte {
    private Pacote pacote;
    private Veiculo veiculo;

    public Transporte(Pacote pacote, Veiculo veiculo){
        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    public Pacote getPacote() {
        return pacote;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }


    public void trajetoria(){
        if(!veiculo.validacaoDeCorrida()||!pacote.validarPacote()) { //criei uma validação em cada classe para confirmar é possível fazer a entrega.
            System.out.println("Não é possível fazer a entrega, pois faltam informações!");
            return;
        }
        if (getPacote().getPeso()> getVeiculo().getCapacidadeEmKg()) { //não da  para entregar se o peso do produto for maior que a capacidade em kg do veículo
            System.out.println("Produto muito pesado para o veículo fazer a entrega!");
            return;
        }
        System.out.printf("Levando pacote %s no veículo %s", pacote.getCodigo(), veiculo.getPlaca());
    }

}

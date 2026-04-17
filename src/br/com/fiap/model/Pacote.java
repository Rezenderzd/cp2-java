package br.com.fiap.model;

public class Pacote {
    private String codigo;
    private double peso;
    private String status = "Pendente"; //entrega sempre começa com o status pendente até ser entregue

    public Pacote(String codigo, double peso){
        if(codigo.trim().equals("")){ //deixa o código do produto null caso o usuário não tenha preenchido
            this.codigo = null;
        }else{
            this.codigo = codigo;
        }
        this.peso = peso;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPeso() {
        return peso;
    }

    public String getStatus() {
        return status;
    }

    public void mudaStatus (){
        this.status = "Entregue";
    }

    public boolean validarPacote(){ //se o código for nulo, ele retorna falso fazendo com que, ao fazer a verificação final, ele não consiga prosseguir
        if(this.getCodigo() == null){
            System.out.println("Impossível fazer a entrega!");
            return false;
        }
        return true;
    }
}

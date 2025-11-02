
public class Celular {
    private String marca;
    private String modelo;
    private String sistemaOperacional;
    private double tamanhoTela;
    private int armazenamento;

    public Celular(String marca, String modelo, String sistemaOperacional, double tamanhoTela, int armazenamento) {
        this.marca = marca;
        this.modelo = modelo;
        this.sistemaOperacional = sistemaOperacional;
        this.tamanhoTela = tamanhoTela;
        this.armazenamento = armazenamento;
    }

    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getSistemaOperacional() {
        return sistemaOperacional;
    }
    public void setSistemaOperacional(String sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
    }

    public double getTamanhoTela() {
        return tamanhoTela;
    }
    public void setTamanhoTela(double tamanhoTela) {
        this.tamanhoTela = tamanhoTela;
    }

    public int getArmazenamento() {
        return armazenamento;
    }
    public void setArmazenamento(int armazenamento) {
        this.armazenamento = armazenamento;
    }

    public void ligar() {
        System.out.println("Celular ligado.");
    }
    public void tirarFoto() {
        System.out.println("Foto tirada!");
    }
    public void fazerChamada(String numero) {
        System.out.println("Ligando para " + numero);
    }
    public void enviarMensagem(String contato, String mensagem) {
        System.out.println("Enviando mensagem para " + contato + ": " + mensagem);
    }
    public void acessarInternet() {
        System.out.println("Acessando a internet...");
    }


}

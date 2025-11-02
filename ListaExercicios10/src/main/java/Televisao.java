
public class Televisao {
    private String marca;
    private double tamanhoTela;
    private String resolucao;
    private String tipo;
    private String cor;

    public Televisao(String marca, double tamanhoTela, String resolucao, String tipo, String cor) {
        this.marca = marca;
        this.tamanhoTela = tamanhoTela;
        this.resolucao = resolucao;
        this.tipo = tipo;
        this.cor = cor;
    }

    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getTamanhoTela() {
        return tamanhoTela;
    }
    public void setTamanhoTela(double tamanhoTela) {
        this.tamanhoTela = tamanhoTela;
    }

    public String getResolucao() {
        return resolucao;
    }
    public void setResolucao(String resolucao) {
        this.resolucao = resolucao;
    }

    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }

    public void ligar() {
        System.out.println("A TV foi ligada.");
    }
    public void desligar() {
        System.out.println("A TV foi desligada.");
    }
    public void mudarCanal(int canal) {
        System.out.println("Mudando para o canal " + canal + ".");
    }
    public void aumentarVolume() {
        System.out.println("Aumentando o volume.");
    }
    public void conectarInternet() {
        System.out.println("A TV está conectada à internet.");
    }


}


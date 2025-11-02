public class Carro {
    private String marca;
    private String modelo;
    private String cor;
    private String placa;
    private int ano;

    public Carro(String marca, String modelo, String cor, String placa, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.placa = placa;
        this.ano = ano;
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

    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getAno() {
        return ano;
    }
    public void setAno(int ano) {
        this.ano = ano;
    }


    public void ligar() {
        System.out.println("O carro está ligado.");
    }
    public void acelerar() {
        System.out.println("O carro está acelerando.");
    }
    public void frear() {
        System.out.println("O carro está freando.");
    }
    public void buzinar() {
        System.out.println("Biiiii!");
    }
    public void desligar() {
        System.out.println("O carro foi desligado.");
    }

}

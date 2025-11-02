
public class Cadeira {
    private String material;
    private String cor;
    private double altura;
    private String tipo;
    private double pesoSuportado;

    public Cadeira(String material, String cor, double altura, String tipo, double pesoSuportado) {
        this.material = material;
        this.cor = cor;
        this.altura = altura;
        this.tipo = tipo;
        this.pesoSuportado = pesoSuportado;
    }

    public String getMaterial() {
        return material;
    }
    public void setMaterial(String material) {
        this.material = material;
    }

    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }

    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }

    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPesoSuportado() {
        return pesoSuportado;
    }
    public void setPesoSuportado(double pesoSuportado) {
        this.pesoSuportado = pesoSuportado;
    }

    public void serOcupada() {
        System.out.println("A cadeira está sendo usada.");
    }
    public void girar() {
        System.out.println("A cadeira está girando.");
    }
    public void reclinar() {
        System.out.println("A cadeira está reclinando.");
    }
    public void serMovida() {
        System.out.println("A cadeira foi movida de lugar.");
    }
    public void serLimpa() {
        System.out.println("A cadeira foi limpa.");
    }


}

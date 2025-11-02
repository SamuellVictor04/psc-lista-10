
public class Relogio {
    private String marca;
    private String tipo;
    private String cor;
    private String material;
    private boolean resistenteAgua;

    public Relogio(String marca, String tipo, String cor, String material, boolean resistenteAgua) {
        this.marca = marca;
        this.tipo = tipo;
        this.cor = cor;
        this.material = material;
        this.resistenteAgua = resistenteAgua;
    }

    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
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

    public String getMaterial() {
        return material;
    }
    public void setMaterial(String material) {
        this.material = material;
    }

    public boolean getResistenteAgua() {
        return resistenteAgua;
    }
    public void setResistenteAgua(boolean resistenteAgua) {
        this.resistenteAgua = resistenteAgua;
    }

    public void marcarHora() { System.out.println("O relógio está marcando as horas."); }
    public void despertar() { System.out.println("O alarme está tocando!"); }
    public void cronometrar() { System.out.println("Cronômetro iniciado."); }
    public void ajustarHora() { System.out.println("Ajustando a hora..."); }
    public void mostrarData() { System.out.println("Mostrando a data atual."); }


}

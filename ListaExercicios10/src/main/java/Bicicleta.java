
public class Bicicleta {
    private String cor;
    private String tamanho;
    private String tipoFreio;
    private int numeroMarchas;
    private String materialQuadro;

    public Bicicleta(String cor, String tamanho, String tipoFreio, int numeroMarchas, String materialQuadro) {
        this.cor = cor;
        this.tamanho = tamanho;
        this.tipoFreio = tipoFreio;
        this.numeroMarchas = numeroMarchas;
        this.materialQuadro = materialQuadro;
    }

    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getTamanho() {
        return tamanho;
    }
    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getTipoFreio() {
        return tipoFreio;
    }
    public void setTipoFreio(String tipoFreio) {
        this.tipoFreio = tipoFreio;
    }

    public int getNumeroMarchas() {
        return numeroMarchas;
    }
    public void setNumeroMarchas(int numeroMarchas) {
        this.numeroMarchas = numeroMarchas;
    }

    public String getMaterialQuadro() {
        return materialQuadro;
    }
    public void setMaterialQuadro(String materialQuadro) {
        this.materialQuadro = materialQuadro;
    }

    public void pedalar() {
        System.out.println("A bicicleta está sendo pedalada.");
    }
    public void frear() {
        System.out.println("A bicicleta está freando.");
    }
    public void virar(String direcao) {
        System.out.println("Virando para a " + direcao + ".");
    }
    public void acelerar() {
        System.out.println("A bicicleta está acelerando.");
    }
    public void parar() {
        System.out.println("A bicicleta parou.");
    }


}

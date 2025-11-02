
public class Computador {
    private String processador;
    private int memoriaRAM;
    private int armazenamento;
    private String sistemaOperacional;
    private double tamanhoTela;

    public Computador(String processador, int memoriaRAM, int armazenamento, String sistemaOperacional, double tamanhoTela) {
        this.processador = processador;
        this.memoriaRAM = memoriaRAM;
        this.armazenamento = armazenamento;
        this.sistemaOperacional = sistemaOperacional;
        this.tamanhoTela = tamanhoTela;
    }

    public String getProcessador() {
        return processador;
    }
    public void setProcessador(String processador) {
        this.processador = processador;
    }

    public int getMemoriaRAM() {
        return memoriaRAM;
    }
    public void setMemoriaRAM(int memoriaRAM) {
        this.memoriaRAM = memoriaRAM;
    }

    public int getArmazenamento() {
        return armazenamento;
    }
    public void setArmazenamento(int armazenamento) {
        this.armazenamento = armazenamento;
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

    public void ligar() {
        System.out.println("Computador ligado.");
    }
    public void desligar() {
        System.out.println("Computador desligado.");
    }
    public void processarDados() {
        System.out.println("Processando dados...");
    }
    public void salvarArquivo() {
        System.out.println("Arquivo salvo.");
    }
    public void executarPrograma(String programa) {
        System.out.println("Executando " + programa + ".");
    }


}


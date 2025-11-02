public class Animal {
    private String especie;
    private int idade;
    private double peso;
    private String cor;
    private String nome;

    public Animal(String especie, int idade, double peso, String cor, String nome) {
        this.especie = especie;
        this.idade = idade;
        this.peso = peso;
        this.cor = cor;
        this.nome = nome;
    }

    public String getEspecie() {
        return especie;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void comer() {
        System.out.println(nome + " está comendo.");
    }
    public void dormir() {
        System.out.println(nome + " está dormindo.");
    }
    public void correr() {
        System.out.println(nome + " está correndo.");
    }
    public void emitirSom() {
        System.out.println(nome + " está emitindo som.");
    }
    public void brincar() {
        System.out.println(nome + " está brincando.");
    }

}

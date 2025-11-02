public class Pessoa {
    // Atributos privados
    private String nome;
    private int idade;
    private String cpf;
    private String email;
    private double altura;

    public Pessoa(String nome, int idade, String cpf, String email, double altura) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        this.email = email;
        this.altura = altura;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }

    public void andar() {
        System.out.println(nome + " está andando.");
    }
    public void comer() {
        System.out.println(nome + " está comendo.");
    }
    public void dormir() {
        System.out.println(nome + " está dormindo.");
    }
    public void falar(String mensagem) {
        System.out.println(nome + " diz: " + mensagem);
    }
    public void trabalhar() {
        System.out.println(nome + " está trabalhando.");
    }


}


public class Principal {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa("Ana", 25, "123.456.789-00", "ana@email.com", 1.68);
        Carro carro = new Carro("Toyota", "Corolla", "Prata", "ABC-1234", 2022);
        Animal animal = new Animal("Cachorro", 3, 12.5, "Marrom", "Bolt");
        Computador computador = new Computador("Intel i5", 16, 512, "Windows 11", 15.6);
        Celular celular = new Celular("Samsung", "Galaxy S24", "Android", 6.7, 256);
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", "Romance", 256, "Principis");
        Bicicleta bicicleta = new Bicicleta("Vermelha", "M", "Disco", 21, "Alumínio");
        Relogio relogio = new Relogio("Casio", "Digital", "Preto", "Aço", true);
        Cadeira cadeira = new Cadeira("Madeira", "Marrom", 1.2, "Fixa", 120);
        Televisao tv = new Televisao("LG", 55.0, "4K", "Smart", "Preta");

        // Usando métodos e getters
        pessoa.falar("Olá, mundo!");
        carro.ligar();
        animal.emitirSom();
        computador.executarPrograma("Intellij");
        celular.enviarMensagem("Maria", "Oi, tudo bem?");
        livro.serLido();
        bicicleta.pedalar();
        relogio.marcarHora();
        cadeira.serOcupada();
        tv.ligar();
        tv.mudarCanal(7);

        // Exemplo de uso de getters e setters
        pessoa.setIdade(26);
        System.out.println(pessoa.getNome() + " agora tem " +
                           pessoa.getIdade() + " anos.");
    }
}

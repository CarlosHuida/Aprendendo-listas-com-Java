import java.util.ArrayList;

public class Pessoa {
    private String nome;
    private int idade;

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

    @Override
    public String toString() {
        return "Nome: " + this.nome + " Idade: " + this.idade;
    }

    static void main(String[] args) {
        Pessoa pessoa0 = new Pessoa();
        pessoa0.setNome("Leon");
        pessoa0.setIdade(21);
        System.out.println(pessoa0);


        Pessoa pessoa1 = new Pessoa();
        pessoa1.setNome("Chris");
        pessoa1.setIdade(25);

        Pessoa pessoa2 = new Pessoa();
        pessoa2.setNome("Jill");
        pessoa2.setIdade(23);


        Pessoa pessoa3 = new Pessoa();
        pessoa3.setNome("Wesker");
        pessoa3.setIdade(26);



        ArrayList <Pessoa> listaDePessoas = new ArrayList<>();
        listaDePessoas.add(pessoa0);
        listaDePessoas.add(pessoa1);
        listaDePessoas.add(pessoa2);
        listaDePessoas.add(pessoa3);
        System.out.println("Tamanho da lista: " + listaDePessoas.size() );
        System.out.println("Primeira pessoa da lista: " + listaDePessoas.get(0));
        System.out.println("Lista completa :" + listaDePessoas);

    }
}

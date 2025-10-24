/**
 * Classe para criar objeto Pessoa
 * @author Luiz Felipe de Oliveira
 * @since Classe criada em 12/09/2024
 */
public class Pessoa {
    
    String nome;
    int idade;
    float altura, peso;
    
    //Método Construtor da classe
    public Pessoa(String nome, int idade, float altura, float peso){
        this.nome = nome;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
    }
            
    //Método comum para exibir os dados do objeto Pessoa
    public void exibirDadosPessoas(){
        System.out.println("");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
        System.out.println("Peso: " + peso);
        System.out.println("IMC: " + calcularIMC());
    }
    
    //Metodo para calcular o IMC da Pessoa
    public float calcularIMC(){
        return peso/(altura * altura);
    }
}//fim da classe

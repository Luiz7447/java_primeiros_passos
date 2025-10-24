/**
 * Classe para instanciar objetos da classe Pessoa
 * @author Luiz Felipe de Oliveira
 * @since Classe criada em 12/09/2024
 */
public class Cadastro {
    public static void main(String[] args) {
        Pessoa a, b, c;
        a = new Pessoa("Luiz", 19, 1.80f, 72);
        b = new Pessoa("Miranha", 24, 1.84f, 60);
        
        a.exibirDadosPessoas();        
        b.exibirDadosPessoas();
        
    }
}//fim da classe

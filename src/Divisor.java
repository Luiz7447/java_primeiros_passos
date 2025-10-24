//Sessãp de importação de bibliotecas
import javax.swing.JOptionPane;

/**
 * Classe para demonstar os primeiros passos na linguagem Java
 * @author Luiz Felipe de Oliveira
 * @since Classe criada em 12/09/2024
 */
public class Divisor {
    public static void main (String []fatec){
        System.out.println("Alô mundo, estou aqui!!!");
        System.out.println("Luiz Felipe de Oliveira");
        
        int a, b;
        String numA, numB;
        float divi;
        numA = JOptionPane.showInputDialog("Digite o valor de A: ");
        numB = JOptionPane.showInputDialog("Digite o valor de B: ");
        
        a = Integer.parseInt(numA);
        b = Integer.parseInt(numB);
        
        divi = (float)a/b;
        
        //JOptionPane.showmessageDialog(1,2,3,4);
        //1 - null/this
        //2 - Texto dentro da caixa
        //3 - Titulo da janea
        //4 - Ícone (-1 a 3)
        JOptionPane.showMessageDialog(null, "A divisão de " + a + " por " + b + " é: " + divi,"Resultado", 1);
    }//fim do main
}//fim da classe

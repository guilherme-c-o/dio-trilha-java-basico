

public class oparedores {
    public static void main(String[] args) {
        // Símbolos especiais que tem um significado próprio para a linguagem e estão associados a determinadas operações

        /*
        atribuição =
        igualdade ==
        adição +
        subtração -
        multiplicação *
        divisão /
        resto da divisão %
        */

        double soma = 10.5 + 15.7;
        int subtracao = 113 - 25;
        int multiplicacao = 20 * 7;
        int divisao = 15 / 3;
        int modulo = 18 % 3;
        double resultado = (10 * 7) + (20 * 4);

        /*
        incremento ++
        decremento --
        */
        int numero = 5;

        // incremento
        numero++; // é o mesmo que nomero = numero + 1
        System.out.println(numero); //se colocar o ++ antes da variavel ele vai incrementar e depois fazer o print. 
                                    // Se colocar o ++ depois da variavel ele vai fazer o print e depois incrementrar.

        // decremento
        numero--; // é o mesmo que nomero = numero - 1
        System.out.println(numero); //se colocar o -- antes da variavel ele vai decrementar e depois fazer o print. 
                                    // Se colocar o -- depois da variavel ele vai fazer o print e depois decrementrar.
        
        // ! inverte o valor do booleano
        boolean variavel = true;

        System.out.println(!variavel); // false
        System.out.println(variavel); // true

        variavel = !variavel; // inverteu o valor

         /*
        Operadores relacionais
        == igualdade
        != Diferente
        < menor que
        <= menor ou igual
        > maior que
        >= maior ou igual
        */
        
        /*
        Operadores Lógicos
        && E
        || OU
        */

        boolean condicao1 = true;
        boolean condicao2 = false;

        if (condicao1 && condicao2){
            System.out.println("As duas condições são verdadeis");
        } else if (condicao1 || condicao2){
            System.out.println("Uma das condições é verdadeira");
        } else{
            System.out.println("Nenhuma das condições são verdadeiras");
        }

    }
}

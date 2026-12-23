public class TiposVariaveis {
    public static void main(String[] args) throws Exception {
        /*
         * No Java, existem algumas palavras reservadas para 
         * a representação dos tipos de dados básicos que precisam 
         * ser manipulados para a construção de programas. 
         * Estes tipos de dados são conhecidos como tipos primitivos 
         * (Primitive Types).
        */

        /*
          * Os oito tipos primitivos em Java são: 
          * int;
          * byte; 
          * short;
          * long;
          * float;
          * double;
          * boolean;
          * char.
          * Esses tipos não são considerados objetos, e portanto representam valores brutos. 
          * Eles são armazenados diretamente na pilha de memória. (Memory stack)
        */

        //Tipos Primitivos

        byte valorByte = 12;
        /*
         * Memória de 1 byte
         * Valor mínimo de -128
         * Valor maximo de 127
        */
        
        short valorMinimoShort = 3276;
        /*
         * Memória de 2 byte
         * Valor mínimo de -32768
         * Valor maximo de 32767
        */

        int valorMinimoInt = 214748364;
        /*
         * Memória de 4 byte
         * Valor mínimo de -2147483648
         * Valor maximo de 2147483647
        */

        long valorMinimoLong = 922337203685477580L;
        /*
         * Memória de 8 byte
         * Valor mínimo de -9223372036854775808
         * Valor maximo de 9223372036854775807
        */

        //Os tipos primitivos que podem conter partes fracionárias:
        
        float valorFloat = 3.40F; 
        /*
         * Memória de 4 bytes
         * Valor Minimo é de 3.4028E + 28;
         * Valor Maximo é de 3.4028E + 38;
         * Precisão é de 6 – 7 dígitos
        */
        
        double valorDouble = 1.79;
        /*
         * Memória de 8 bytes
         * Valor minimo é de -1.7976E + 308
         * Valor maximo é de 1.7976E + 308
         * 15 dígitos
        */

        /*
         * Apesar de o tipo **float** ocupar metade da memória 
         * consumida do que um tipo double, ele é menos utilizado. 
         * Ele sofre de uma limitação que compromete seu uso em 
         * determinadas situações: somente mantém uma precisão 
         * decimal entre 6 e 7 dígitos.
         * 
         * Atualmente, com os computadores modernos, se tornou 
         * desnecessário utilizar os tipos `short` e `byte`, 
         * pois não precisamos nos preocupar tanto assim com o 
         * espaço de memória reduzido.
         * 
         * Da mesma forma, dificilmente utilizaremos o tipo `long`, 
         * pois não é tão comum trabalharmos com valores tão grandes.
         * 
         * Portanto, para representar números, na grande maioria das 
         * vezes utilizaremos o tipo `int` para representar números 
         * inteiros ou `double` para representar números fracionados.
        */

        /*
         * O ponto mais relevante em compreender a definição dos 
         * tipos de dados é o momento da definição do tipo para uma 
         * variável. Qual tipo de dados eu utilizaria para determinar 
         * a idade de uma pessoa ou o salário de um funcionário?
        */

         //Declaração de Variáveis

        /*
         * Variável é uma identificação de um espaço em memória 
         * utilizado pelo nosso programa. Seguindo as convenções em 
         * linguagem de programação, toda variável é composta por: 
         * tipo de dados + identificação + valor atribuído.
        */

        /*
         * A estrutura padrão para se declarar uma variável sempre é:
         * <Tipo> <nomeVariavel> <atribuicaoDeValorOpcional>
        */
        //Exemplo:
        int idade; //Tipo "int", nome "idade", com nenhum valor atribuído.
        int anoFabricacao = 2021; //tipo "int", nome "anoFabricacao", com valor 2021.
        double salarioMinimo = 2.500; //tipo "double", nome "salarioMinimo", valor 2.500.
        
    }
}

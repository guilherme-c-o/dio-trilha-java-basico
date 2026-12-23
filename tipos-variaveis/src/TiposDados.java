public class TiposDados {
    public static void main(String[] args) {
            /*
             * Atenção: existe algumas peculiaridades a trabalhar com alguns tipos
             *  específicos. Observe no exemplo abaixo:
            */
            byte idade = 123;
            short ano = 2021;
            int cep = 21070333; // se começar com zero, talvez tenha que ser outro tipo
            long cpf = 98765432109L; // se começar com zero, talvez tenha que ser outro tipo
            float pi = 3.14F;
            double salario = 1275.33;

            /*
             * Observe que o tipo long precisa terminar com L, 
             * o tipo float precisa terminar com F e alguns cenários 
             * do dia-a-dia podem estimular uma alteração de tipos de 
             * dados convencional.
            */

            /*
             * Muitas vezes criamos uma variável, definimos um valor correspondente, 
             * manipulamos esta variável e temos consciência de seu valor na aplicação. 
             * Mas cuidado !!
            */

            /*
             * Java é fortemente "tipado"
            */

            // TiposEVariaveis.java

            short numeroCurto = 1;
            int numeroNormal = numeroCurto;
            short numeroCurto2 = (short) numeroNormal;
            /*
             * Por mais que temos ciência que valor de numeroNormal cabe é um short, 
             * o Java não permite correr o risco.
            */
        }
}

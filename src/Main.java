
    import java.util.Scanner;

    public class Main {

        // Função recursiva para calcular o resto da divisão
        public static int restoDivisao(int dividendo, int divisor) {
            // Tratamento de divisor zero
            if (divisor == 0) {
                throw new ArithmeticException("Divisão por zero não é permitida.");
            }

            // Caso base: quando o dividendo é menor que o divisor
            if (dividendo < divisor) {
                return dividendo;
            }

            // Chamada recursiva: subtraímos o divisor do dividendo
            return restoDivisao(dividendo - divisor, divisor);
        }

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Entrada dos valores
            System.out.print("Digite o dividendo: ");
            int dividendo = scanner.nextInt();

            System.out.print("Digite o divisor: ");
            int divisor = scanner.nextInt();

            // Chamada da função recursiva
            int resto = restoDivisao(dividendo, divisor);

            // Saída
            System.out.println("O resto da divisão de " + dividendo + " por " + divisor + " é: " + resto);

            scanner.close();
        }
    }


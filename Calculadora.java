import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Bem-vindo à Calculadora!");
            System.out.print("Digite o primeiro número: ");
            double num1 = sc.nextDouble();

            System.out.print("Digite o operador (+, -, *, /, r ou x para sair): ");
            char op = sc.next().charAt(0);

            if (op == 'x') {
                System.out.println("Até a próxima!");
                break;
            }

            double resultado;

            if (op == 'r') {
                if (num1 < 0) {
                    System.out.println("Erro: Não é possível calcular a raiz de número negativo.");
                    continue;
                }
                resultado = Math.sqrt(num1);
                System.out.println("Resultado: " + resultado);
            } else {
                System.out.print("Digite o segundo número: ");
                double num2 = sc.nextDouble();

                switch (op) {
                    case '+':
                        resultado = num1 + num2;
                        System.out.println("Resultado: " + resultado);
                        break;
                    case '-':
                        resultado = num1 - num2;
                        System.out.println("Resultado: " + resultado);
                        break;
                    case '*':
                        resultado = num1 * num2;
                        System.out.println("Resultado: " + resultado);
                        break;
                    case '/':
                        if (num2 != 0) {
                            resultado = num1 / num2;
                            System.out.println("Resultado: " + resultado);
                        } else {
                            System.out.println("Erro: Divisão por zero não é permitida.");
                            continue;
                        }
                        break;
                    default:
                        System.out.println("Operador inválido!");
                        continue;
                }
            }

            if (resultado >= 2 && resultado == (int) resultado) {
                int inteiro = (int) resultado;
                if (ehPrimo(inteiro)) {
                    System.out.println("O número " + inteiro + " é primo.");
                } else {
                    System.out.println("O número " + inteiro + " não é primo.");
                }
            }

            System.out.println(); 
        }

        sc.close();
    }

    public static boolean ehPrimo(int numero) {
        if (numero < 2) return false;
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) return false;
        }
        return true;
    }
}


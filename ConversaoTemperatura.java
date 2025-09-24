import java.util.Scanner;

public class ConversaoTemperatura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Receber temperatura em Celsius
        System.out.print("Digite a temperatura em graus Celsius: ");
        double celsius = sc.nextDouble();

        // Converter para Fahrenheit
        double fahrenheit = (celsius * 9/5) + 32;

        // Converter para Kelvin
        double kelvin = celsius + 273.15;

        // Exibir resultados
        System.out.printf("Temperatura em Fahrenheit: %.2f°F%n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2fK%n", kelvin);

        sc.close();
    }
}

public class CalculoIMC {
    public static void main(String[] args) {
        double peso = 70;
        double altura = 1.75;

        double imc = calcularIMC(peso, altura);
        System.out.println("IMC calculado: " + imc);

        classificarIMC(imc);
    }

    public static double calcularIMC(double peso, double altura) {

        return peso / altura;
    }

    public static void classificarIMC(double imc) {
        if (imc < 18.5) {
            System.out.println("Abaixo do peso");
        } else if (imc < 24.9) {
            System.out.println("Peso normal");
        } else if (imc < 29.9) {
            System.out.println("Sobrepeso");
        } else {
            System.out.println("Obesidade");
        }
    }
}


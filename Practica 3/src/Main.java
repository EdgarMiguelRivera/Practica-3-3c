import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
                Scanner cs = new Scanner(System.in);

                System.out.println("=== CALCULADORA DE ÁREAS ===");
                System.out.println("1. Círculo");
                System.out.println("2. Triángulo");
                System.out.println("3. Rectángulo");
                System.out.println("4. Cuadrado");
                System.out.print("Elige la figura que deseas calcular (1-4): ");

                int opcion = cs.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.print("Ingresa el radio del círculo: ");
                        double radio = cs.nextDouble();
                        double areaCirculo = calcularAreaCirculo(radio);
                        System.out.println("El área del círculo es: " + areaCirculo);
                        break;

                    case 2:
                        System.out.print("Ingresa la base del triángulo: ");
                        double baseT = cs.nextDouble();
                        System.out.print("Ingresa la altura del triángulo: ");
                        double alturaT = cs.nextDouble();
                        double areaTriangulo = calcularAreaTriangulo(baseT, alturaT);
                        System.out.println("El área del triángulo es: " + areaTriangulo);
                        break;

                    case 3:
                        System.out.print("Ingresa la base del rectángulo: ");
                        double baseR = cs.nextDouble();
                        System.out.print("Ingresa la altura del rectángulo: ");
                        double alturaR = cs.nextDouble();
                        double areaRectangulo = calcularAreaRectangulo(baseR, alturaR);
                        System.out.println("El área del rectángulo es: " + areaRectangulo);
                        break;

                    case 4:
                        System.out.print("Ingresa la medida de un lado del cuadrado: ");
                        double lado = cs.nextDouble();
                        double areaCuadrado = calcularAreaCuadrado(lado);
                        System.out.println("El área del cuadrado es: " + areaCuadrado);
                        break;

                    default:
                        System.out.println("Opción no válida. Por favor reinicia el programa y elige un número del 1 al 4.");
                        break;
                }

            }

            public static double calcularAreaCirculo(double radio) {

                return Math.PI * (radio * radio);
            }

            public static double calcularAreaTriangulo(double base, double altura) {

                return (base * altura) / 2;
            }

            public static double calcularAreaRectangulo(double base, double altura) {

                return base * altura;
            }

            public static double calcularAreaCuadrado(double lado) {

                return lado * lado;
            }
        }

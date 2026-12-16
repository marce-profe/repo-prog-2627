import java.util.Random;

/**
 *
 */
public class DemoFor {
    private Moneda moneda;

    /**
     * Constructor
     */
    public DemoFor() {
        moneda = new Moneda();
    }

    /**
     * Saludar 10 veces con for
     */
    public void ejemploFor01() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Hola " + i);
        }
    }


    /**
     * Tirar una moneda 10 veces con for
     */
    public void ejemploFor02() {
        for (int i = 0; i < 10; i++) {
            moneda.tirar();
            System.out.println(i + ": Salio cara? --> " + moneda.esCara());
        }
    }

    /**
     * Tirar una moneda 30 veces
     * contando las veces que ha salido cara y las que ha salido cruz
     */
    public void ejemploFor03() {
        int vecesCara = 0, vecesCruz = 0;

        for (int i = 0; i < 30; i++) {
            moneda.tirar();
            if (moneda.esCara()) {
                vecesCara++;
            } else {
                vecesCruz++;
            }
        }

        System.out.printf("Cara salió %d, y cruz %d veces", vecesCara, vecesCruz);
    }

    /**
     * Impares entre 1 y 19
     * 1, 3, 5, 7, 9, 11, 13, 15, 17, 19
     *
     */
    public void imparesEntre1y20() {
        //Empiezo en uno y salto de 2 en 2 (atención al incremento del for)
        for (int i = 1; i <= 20; i += 2) {
            System.out.printf("%d ", i);
        }
    }

    /**
     * Generar n aleatorios entre -10 y 50 y calcular y escribir el máximo y cuántas veces aparece
     *
     *
     */
    public void maximo(int n) {
        //Inicializo max a un valor por debajo del rango
        int max = -20;
        int vecesMax = 0;

        Random generador = new Random();
        for (int i = 0; i < n; i++) {
            int aleatorio = generador.nextInt(-10, 51);

            if (aleatorio > max) {
                max = aleatorio;
                vecesMax = 0;
            } else if (aleatorio == max) {
                vecesMax++;
            }

        }
    }

    /**
     * Cuenta la cantidad de divisores del parámetro recibido
     * Con for
     */
    public int contarDivisores(int numero) {
        int numDivisores = 0;
        //Compruebo cada posible divisor entre 2 y numero/2 (el mayor divisor posible menor al propio numero)
        for (int testDivisor = 2; testDivisor < numero / 2; testDivisor++) {
            if (numero % testDivisor == 0) {
                numDivisores++;
            }
        }
        return numDivisores;
    }


    /**
     * Ejer 4.14 f)
     * Calcula y devuelve la suma de los divisores de
     * numero - Con for
     */
    public int sumarDivisores(int numero) {

        return 0;
    }

    /**
     * Ejer 4.14 h)
     * Sin método adicional de ayuda
     * Buscamos divisores desde el 2 hasta la mitad del número
     * Si se encuentra alguno sabremos que no es primo, en caso contrario lo será
     * Con for saliendo del bucle con return en cuanto sepamos que no es primo
     */
    public boolean esPrimo(int numero) {

        return true;
    }


    /**
     * Calcula y escribe la siguiente serie
     * 1 + 2 elevado a 2 + 3 elevado a 2 + 4 elevado a 2 +   .... + n elevado a 2
     *
     */
    public void serieCuadrados(int n) {

    }

    /**
     * Genera n pares de números entre 5 y 20 y
     * calcula su producto mediante sumas
     *
     */
    public void productoMedianteSumas(int n) {


    }


    /**
     * Ejer 4.15 a) de la UT4
     * Escribe la siguiente figura
     * Si n = 6 entonces
     * 1   1   1   1   1   1
     * 2   2   2   2   2  2
     * 3   3   3   3   3  3
     * 4   4   4   4   4  4
     * 5   5   5   5   5   5
     * 6   6   6   6   6  6
     */
    public void escribirFiguraA(int n) {

    }

    /**
     * Ejer 4.15 b) de la UT4
     * Escribe la siguiente figura
     * Si n = 6 entonces
     * <p>
     * 1
     * 2   2
     * 3   3   3
     * 4   4   4   4
     * 5   5  5   5   5
     * 6   6   6   6   6  6
     */
    public void escribirFiguraB(int n) {

    }

    /**
     * Ejer 4.15 c) de la UT4
     * Escribe la siguiente figura
     * Si n = 6 entonces
     * <p>
     * 1
     * 1  2
     * 1  2   3
     * 1  2   3    4
     * 1  2    3    4   5
     * 1  2   3   4   5   6
     */
    public void escribirFiguraC(int n) {

    }

    /**
     * Ejer 4.15 d) de la UT4
     * escribe la tabla de multiplicar del 1, del 2,
     * del 3, .... hasta la tabla de numero
     */
    public void escribirTablasMultiplicar(int numero) {

    }


    /**
     * ....1
     * ...2.
     * ..3..
     * .4...
     * 5....
     *
     *
     */
    public void cuadroConPuntos(int n) {

    }

    /**
     * Escribe n puntos en la misma línea
     *
     */
    public void escribirPuntos(int n) {

    }

    /**
     * Mostrar figura para N filas
     * A
     * BB
     * CCC
     * DDDD
     * EEEEE
     * FFFFFF
     * GGGGGGG
     * .........
     * MMMMMMMMMMMM
     *
     *
     */
    public void trianguloLetras(int n) {


    }

    /**
     * Mostrar la siguiente figura
     * ABCD...................Z
     * BCD...................Z
     * CDEF.................Z
     * ..........
     * <p>
     * Z
     */
    public void trianguloLetrasOtro() {


    }

    /**
     * El programa hace una pausa de los milisegundos especificados
     */
    public void esperar(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (Exception e) {
            // ignorar la excepción
        }
    }

    static void main(String[] args) {

        DemoFor demo = new DemoFor();
        demo.contarDivisores(16);
    }
}

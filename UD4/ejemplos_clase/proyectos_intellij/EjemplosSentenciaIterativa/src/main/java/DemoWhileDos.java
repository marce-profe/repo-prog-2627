import java.util.Random;

/**
 *
 */
public class DemoWhileDos {


    /**
     * Constructor
     */
    public DemoWhileDos() {

    }

    /**
     * Ejer 4.14 a)
     * escribe los números que están comprendidos
     * entre el parámetro desde y el parámetro hasta.
     * Si desde = 10 y hasta =30, escribe 10, 11, 12, .... ,30
     * Se escriben 5 números en cada línea formateados a 3 espacios
     */
    public void escribirNumeros(int desde, int hasta) {
        //Llevo la cuenta de los números escritos para saltar de línea cuando sea múltiplo de 5
        int numsEscritos = 0;
        //Uso el propio parámetro desde como variable de control, y la voy incrementando
        while (desde <= hasta) {
            System.out.printf("%3d", desde);
            desde++;
            //Controlamos si toca salto de línea
            numsEscritos++;
            if (numsEscritos % 5 == 0) {
                System.out.println();
            }
        }

    }

    /**
     * Ejer 4.14 b)
     * <p>
     * Mostrar números pares entre 2 y 50
     */
    public void mostrarPares() {
        int actual = 2;
        final int objetivo = 50;
        while (actual <= objetivo) {
            if (actual % 2 == 0) {
                System.out.printf("%d ", actual);
            }
            actual++;
        }
    }

    /**
     * Ejer 4.14 c)
     * genera y escribe  los   aleatorios entre 1 y 100 parando  el
     * proceso cuando se generan 30 o bien cuando salga un 99. El método cuenta también las
     * veces que sale el 12 y devuelve este valor.
     * En cada línea se escriben 8 números
     */
    public int generarAleatorios() {
        //En esta clase no hay una instancia de Random como atributo. La genero cuando la necesito
        Random generador = new Random();

        int numsEscritos = 0;
        int vecesNum12 = 0;

        while (numsEscritos <= 30) {
            //Entiendo que se excluye el 100. Al gusto de cada uno
            int aleatorio = generador.nextInt(1, 100);
            System.out.printf("%3d", aleatorio);

            if (aleatorio == 12) {
                vecesNum12++;
            }

            if (aleatorio == 99) {
                //Terminamos el bucle. Podría evitarse añadiendo aleatorio != 99 en la condición del while
                break;
            }

            //Controlamos si toca salto de línea
            numsEscritos++;
            if (numsEscritos % 8 == 0) {
                System.out.println();
            }
        }


        return vecesNum12;

    }


    /**
     * Ejer 4.14 d)
     * <p>
     * Calcula   y   devuelve   la   suma   de   la   serie 1/1 + 1/2 + 1/3 + 1/4 + ... 1/n
     */
    public double sumarSerie(int n) {
        double sumatorio = 0;
        int denominadorActual = 1;
        while (denominadorActual <= n) {
            sumatorio += 1.0 / denominadorActual;
            denominadorActual++;
        }
        return sumatorio;
    }


    /**
     * Ejer 4.14 e)
     * Calcula   y   devuelve   la   suma   de   la   serie 1/1 - 1/2 + 1/3 - 1/4 + 1/5 - .....
     *
     */
    public double sumarSerieConSigno(int n) {
        double sumatorio = 0;
        int denominadorActual = 1;
        boolean signoPositivo = true;

        while (denominadorActual <= n) {
            if (signoPositivo) {
                sumatorio += 1.0 / denominadorActual;
            } else {
                sumatorio -= 1.0 / denominadorActual;
            }

            signoPositivo = !signoPositivo;
            denominadorActual++;
        }
        return sumatorio;
    }

    /**
     * Ejer 4.14 f)
     * Calcula y devuelve la suma de los divisores de
     * numero
     */
    public int sumarDivisores(int numero) {
        //No cuento el propio número como divisor (aunque lo es). Empiezo en n/2;
        int testDivisor = numero / 2;
        int sumaDivisores = 0;

        while (testDivisor >= 1) {
            if (numero % testDivisor == 0) {
                sumaDivisores += testDivisor;
            }
            testDivisor--;
        }

        return sumaDivisores;
    }

    /**
     * Ejer 4.14 g)
     * Calcula y devuelve la suma de los dígitos de numero
     */
    public int sumarDigitos(int numero) {
        int sumaDigitos = 0;
        while (numero > 0) {
            //Calculamos cada dígito con el resto entre 10
            sumaDigitos += numero % 10;

            //Para descartarlo (vamos hacia el final del bucle), dividimos entre 10
            numero /= 10;
        }

        return sumaDigitos;
    }


    /**
     * Ejer 4.14 h)
     * devuelve true si numero es primo, false en otro caso, Un
     * nº es primo si únicamente tiene como divisores él mismo y la unidad
     * El 1 no se considera primo
     * <p>
     * Contamos los divisores de numero con el método
     * contarDivisores() que dado un nº devuelve el total de divisores que tiene
     */
    public boolean esPrimoV1(int numero) {

        return contarDivisores(numero) == 0;

    }

    /**
     * Cuenta la cantidad de divisores del parámetro recibido
     */
    public int contarDivisores(int numero) {
        //No cuento el 1 como divisor. Empezamos comprobando el 2
        int pruebaDivisor = 2;
        int cantidadDivisores = 0;

        while (pruebaDivisor <= numero / 2) {
            if (numero % pruebaDivisor == 0) {
                cantidadDivisores++;
            }
            pruebaDivisor++;
        }

        return cantidadDivisores;
    }


    /**
     * Ejer 4.14 h)
     * Sin método adicional de ayuda
     * Buscamos divisores desde el 2 hasta la mitad del número
     * Si se encuentra alguno sabremos que no es primo, en caso contrario lo será
     *
     */
    public boolean esPrimoV2(int numero) {
        int divisorPrueba = 2;
        while (divisorPrueba <= numero / 2) {
            if (numero % divisorPrueba == 0) {
                return false;
            }
            divisorPrueba++;
        }
        //Si termina el bucle sin encontrar divisores, es que es primo.
        return true;
    }


    /**
     * Devuelve la tabla de multiplicar del parámetro (hasta el 10)
     */
    public String tablaMultiplicarV2(int numero) {
        String tabla = "";
        //Empezamos en 1 y vamos hasta el 10
        int multiplicador = 1;

        while (multiplicador <= 10) {
            //Formateo los números para que se encolumnen bien. El resultado alineado a la izquierda (por jugar un poco)
            String fila = String.format("%4d x %2d = %-4d\n", numero, multiplicador, numero * multiplicador);
            tabla += fila;
            multiplicador++;
        }

        return tabla;
    }

    /**
     * Borrar la pantalla
     */
    public void borrarPantalla() {
        System.out.print('\u000C');
    }

    /**
     * Generar aletorios entre 0 y 100 incluidos. Parar el proceso cuando salga el 0
     * Hay que calcular y mostrar en pantalla la suma de los impares, el producto de los pares,
     * cuántos son múltiplos de 6 y múltiplos de 3 y cuántos acaban en 7
     */
    public void ejemplo01() {
        Random generador = new Random();
        int sumaImpares = 0, multiplo3 = 0, multiplo6 = 0, termina7 = 0;
        long productoPares = 1;

        int aleatorio;
        System.out.println("Números aleatorios generados: ");
        do {

            aleatorio = generador.nextInt(0, 101);
            //El 0 no lo tenemos en cuenta. Saltamos el resto de la iteración
            if (aleatorio == 0)
                continue;


            System.out.printf("%d ", aleatorio);
            if (aleatorio % 2 == 0) {
                productoPares *= aleatorio;
            } else {
                sumaImpares += aleatorio;
            }

            if (aleatorio % 3 == 0) {
                multiplo3++;
            }

            if (aleatorio % 6 == 0) {
                multiplo6++;
            }

            if (aleatorio % 10 == 7) {
                termina7++;
            }

        } while (aleatorio != 0);

        System.out.println();
        //Si salen muchos, el producto pares se puede desbordar y mostrar 0 o valor negativo
        System.out.printf("Suma impares: %d%n" +
                        "Producto pares: %,d%n" + //la coma para que salga el . en los millares
                        "Múltiplos de 3: %d%n" +
                        "Múltiplos de 6: %d%n" +
                        "Acaban en 7: %d%n",
                sumaImpares, productoPares, multiplo3, multiplo6, termina7);

    }

    /**
     * pausa
     */
    public void esperar(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (Exception e) {
            // ignorar la excepción
        }
    }

    static void main(String[] args) {
        DemoWhileDos demo = new DemoWhileDos();

        //Probados y borrada la llamada a los métodos anteriores.

        /*
        int veces12 = demo.generarAleatorios();
        System.out.println("\nSalió el 12: " + veces12);
        */


        /*int n = 3;
        System.out.printf("Suma serie de n con n = %d: %f", n, demo.sumarSerie(n));
        System.out.println();
        System.out.printf("Suma serie con signo de n con n = %d: %f", n, demo.sumarSerieConSigno(n));
        System.out.println();*/

        /*int n = 12;
        System.out.printf("Suma de divisores de %d: %d", n, demo.sumarDivisores(n));
        System.out.println();*/

        /*int num = 4234;
        System.out.printf("Suma digitos de %d: %d", num, demo.sumarDigitos(num));
        System.out.println();*/

        /*int num = 727;
        System.out.printf("Es primo el número %d: %b", num, demo.esPrimoV1(num));
        System.out.println();*/

        /*int num = 13;
        System.out.printf("Es primo el número %d: %b", num, demo.esPrimoV2(num));
        System.out.println();*/

        /*int num = 7;
        System.out.print(demo.tablaMultiplicarV2(num));*/

        //demo.generarAleatorios();

        demo.ejemplo01();


    }
}

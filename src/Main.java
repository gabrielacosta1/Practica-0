public class Main {
    public static void main(String[] args) {

        System.out.println("Ejercicio 1 - mayor10");

        int[] mayores10List = { 11, 12, 34, 56 };
        int[] noMayores10List = { 11, 12, 9, 56 };

        System.out.println(mayor10(mayores10List));
        System.out.println(mayor10(noMayores10List));

        System.out.println("Ejercicio 2 - multiplo5AlgunoMayor10");

        int[] mayores100ListMultiplos = { 15, 20, 200, 25, 45 };
        int[] mayores100ListNoMultiplos = { 15, 20, 31, 200, 45 };

        System.out.println(multiplo5AlgunoMayor10(mayores100ListMultiplos));
        System.out.println(multiplo5AlgunoMayor10(mayores100ListNoMultiplos));

        System.out.println("Ejercicio 3 - pertenecenTodos");

        int[] elemento1 = { 1, 2 };
        int[] elemento2 = { 4, 1 };
        int[] elemento3 = { 2, 2 };

        int[] arreglo1 = { 3, 2, 1 };
        int[] arreglo2 = { 1, 2, 3 };

        System.out.println(pertenecenTodos(elemento1, arreglo1));
        System.out.println(pertenecenTodos(elemento2, arreglo2));
        System.out.println(pertenecenTodos(elemento3, arreglo2));

    }

    public static boolean mayor10(int[] lista) {
        boolean todosMayores = true;
        for (int i = 0; i < lista.length; i++) {
            todosMayores = todosMayores && lista[i] > 10;
        }
        return todosMayores;
    }

    public static boolean multiplo5AlgunoMayor10(int[] lista) {
        boolean algunosMayores = false;
        boolean todosMultiplos = true;
        for (int i = 0; i < lista.length; i++) {
            todosMultiplos = todosMultiplos && lista[i] % 5 == 0;
            algunosMayores = algunosMayores || lista[i] > 100;
        }
        return todosMultiplos && algunosMayores;
    }

    public static boolean pertenecenTodos(int[] elems, int[] arreglo) {
        if (elems == null) {
            return true;
        }
        if (arreglo == null) {
            return false;
        }

        boolean seEncuentra = false;
        boolean esSubconjunto = true;

        for (int i = 0; i < elems.length; i++) {
            for (int j = 0; j < arreglo.length; j++) {
                seEncuentra = seEncuentra || elems[i] == arreglo[j];
            }
            esSubconjunto = esSubconjunto && seEncuentra;
        }
        return esSubconjunto;
    }

}

import java.util.Arrays;

public class Matriz {
    public static void main(String[] args) {
        int[][] matriz = {
                { 1, -2, 3 }, // Fila 0
                { 4, -5, 6 }, // Fila 1
                { 7, -8, 9 } // Fila 2
        };

        int[][] matriz1 = {
                { 1, 2, 3 },
                { 4, 5, 6 }
        };
        int[][] matriz2 = {
                { 1, 2, 3 },
                { 4, 5, 5 }
        };
        int[][] matriz3 = {
                { 1, 2, 3 },
                { 2, 4, 6 }
        };

        imprimirFila(matriz);
        imprimirColumna(matriz);
        System.out.println("Imprimo la suma");
        System.out.println(sumarTodo(matriz));

        System.out.println("Imprimo las sumas de las filas");
        System.out.println(Arrays.toString(sumarFilas(matriz)));

        System.out.println("Imprimo las sumas de las columnas");
        System.out.println(Arrays.toString(sumarColumnas(matriz)));

        System.out.println("Hay algun negativo en todas las filas?");
        System.out.println(tieneNegativos(matriz));

        System.out.println("Imprimo primera matriz");
        System.out.println(filasCrecientesParImpar(matriz1));

        System.out.println("Imprimo segunda matriz");
        System.out.println(filasCrecientesParImpar(matriz2));

        System.out.println("Imprimo tercera matriz");
        System.out.println(filasCrecientesParImpar(matriz3));

    }

    static void imprimirFila(int[][] matriz) {
        System.out.println("Imprimo las filas");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.println(matriz[i][j]);
            }
        }
    }

    static void imprimirColumna(int[][] matriz) {
        System.out.println("Imprimo las columnas");
        for (int i = 0; i < matriz[0].length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.println(matriz[j][i]);
            }
        }
    }

    static int sumarTodo(int[][] matriz) {
        int sumaTotal = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                sumaTotal = sumaTotal + matriz[i][j];
            }
        }
        return sumaTotal;
    }

    static int[] sumarFilas(int[][] matriz) {
        int[] sumas = new int[matriz.length];
        for (int i = 0; i < matriz.length; i++) {
            int sumaTotal = 0;
            for (int j = 0; j < matriz[0].length; j++) {
                sumaTotal = sumaTotal + matriz[i][j];
            }
            sumas[i] = sumaTotal;
        }
        return sumas;
    }

    static int[] sumarColumnas(int[][] matriz) {
        int[] sumas = new int[matriz.length];
        for (int i = 0; i < matriz[0].length; i++) {
            int sumaTotal = 0;
            for (int j = 0; j < matriz.length; j++) {
                sumaTotal = sumaTotal + matriz[j][i];
            }
            sumas[i] = sumaTotal;
        }
        return sumas;
    }

    static boolean tieneNegativos(int[][] matriz) {
        boolean todosTienenNegativo = true;
        for (int i = 0; i < matriz.length; i++) {
            boolean hayNegativo = false;
            for (int j = 0; j < matriz.length; j++) {
                hayNegativo = hayNegativo || matriz[i][j] < 0;
            }
            todosTienenNegativo = todosTienenNegativo && hayNegativo;
        }
        return todosTienenNegativo;
    }

    static boolean filasCrecientesParImpar(int[][] matriz) {
        return filasCrecientes(matriz) && columnasParImpar(matriz);

    }

    static boolean filasCrecientes(int[][] matriz) {
        boolean todasCrecientes = true;
        for (int i = 0; i < matriz.length; i++) {
            int menor = matriz[i][0];
            boolean filaCreciente = true;
            for (int j = 1; j < matriz[0].length; j++) {
                filaCreciente = filaCreciente && menor < matriz[i][j];
                menor = matriz[i][j];
            }
            todasCrecientes = todasCrecientes && filaCreciente;
        }
        return todasCrecientes;
    }

    static boolean columnasParImpar(int[][] matriz) {
        boolean todasParImpar = true;
        for (int i = 0; i < matriz[0].length; i++) {
            boolean elementoPar = false;
            boolean elementoImpar = false;

            boolean columnaParImpar = true;

            for (int j = 0; j < matriz.length; j++) {
                elementoPar = elementoPar || matriz[j][i] % 2 == 0;
                elementoImpar = elementoImpar || matriz[j][i] % 2 != 0;
                columnaParImpar = elementoImpar && elementoPar;
            }
            todasParImpar = todasParImpar && columnaParImpar;
        }
        return todasParImpar;
    }
}

import java.util.Arrays;

public class Matriz {
    public static int[][] crearMatriz(int[][] contenido) {
        return contenido;
    }

    public static int[][] rellenarMatriz(int[][] contenido) {
        contenido[0] = new int[] { 0, 30, 2,5 };
        contenido[1] = new int[] { 75, 0 };
        contenido[2] = new int[] { -2, 9, 11 };
        return contenido;
    }

    public static int[][] mostrarMatriz(int[][] contenido) {
        for (int[] is : contenido) {
            System.out.println(Arrays.toString(is));
        }
        return contenido;
    }
}

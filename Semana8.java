import java.util.Arrays;

public class Semana8 {

    public static void main(String[] args) {

        String[] palabras = {"perro", "gato", "elefante", "caballo"};

        Arrays.sort(palabras);

        for (String palabra : palabras) {
            System.out.println(palabra);
        }
    }
}

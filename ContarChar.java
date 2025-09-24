
public class ContarChar {

    public static int contar(String texto, char objetivo) {

        if (texto.isEmpty()) {
            return 0;
        }

        char primero = texto.charAt(0);

        if (primero == objetivo) {
            return 1 + contar(texto.substring(1), objetivo);
        } else {
            return contar(texto.substring(1), objetivo);
        }
    }
}
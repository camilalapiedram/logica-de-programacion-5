import java.util.*;

public class DiccionarioJava {
    public static void main(String[] args) {
        // 1. Crear el diccionario Español-Inglés con al menos 20 palabras
        HashMap<String, String> diccionario = new HashMap<>();
        diccionario.put("mapa", "map");
        diccionario.put("montaña", "mountain");
        diccionario.put("adiós", "goodbye");
        diccionario.put("amor", "love");
        diccionario.put("bailar", "dance");
        diccionario.put("puerta", "door");
        diccionario.put("dinero", "money");
        diccionario.put("lluvia", "rain");
        diccionario.put("maravilloso", "wonderful");
        diccionario.put("flor", "flower");
        diccionario.put("sueño", "dream");
        diccionario.put("pregunta", "question");
        diccionario.put("lanzar", "throw");
        diccionario.put("entender", "understand");
        diccionario.put("mano", "hand");
        diccionario.put("cerebro", "brain");
        diccionario.put("mitad", "half");
        diccionario.put("saber", "know");
        diccionario.put("verano", "summer");
        diccionario.put("personas", "people");

        // 2. Escoger al azar 5 palabras en español
        List<String> palabras = new ArrayList<>(diccionario.keySet());
        Collections.shuffle(palabras);
        List<String> seleccionadas = palabras.subList(0, 5);

        Scanner scanner = new Scanner(System.in);
        int correctas = 0;
        int incorrectas = 0;

        // 3. Pedir al usuario la traducción y comprobar
        for (String palabra : seleccionadas) {
            System.out.print("Traduce al inglés la palabra '" + palabra + "': ");
            String respuesta = scanner.nextLine().trim().toLowerCase();

            String traduccionCorrecta = diccionario.get(palabra).toLowerCase();
            if (respuesta.equals(traduccionCorrecta)) {
                System.out.println("✅ Correcto!");
                correctas++;
            } else {
                System.out.println("❌ Incorrecto. La respuesta correcta es: " + traduccionCorrecta);
                incorrectas++;
            }
        }

        // 4. Mostrar resultados
        System.out.println("\nResultados:");
        System.out.println("Respuestas correctas: " + correctas);
        System.out.println("Respuestas incorrectas: " + incorrectas);

        scanner.close();
    }

}


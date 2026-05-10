import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

// Importation des classes de la bibliothèque zxcvbn4j que nous avons ajoutée
import com.nulabinc.zxcvbn.Zxcvbn;
import com.nulabinc.zxcvbn.Strength;

public class ValidatorServer {
    public static void main(String[] args) throws IOException {
        // 1. Création d'un serveur web basique qui écoute sur le port 8080
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // 2. On définit ce qui se passe quand on envoie une requête à l'adresse "/check"
        server.createContext("/check", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                // On s'assure qu'on reçoit bien une donnée (POST)
                if ("POST".equals(exchange.getRequestMethod())) {

                    // A. On lit le mot de passe envoyé par ton autre programme Java
                    String password = new String(exchange.getRequestBody().readAllBytes());

                    // B. On utilise l'intelligence de Zxcvbn pour l'analyser
                    Zxcvbn zxcvbn = new Zxcvbn();
                    Strength strength = zxcvbn.measure(password);

                    // C. On récupère le score (Zxcvbn renvoie un chiffre de 0 à 4)
                    int scoreInt = strength.getScore();
                    String scoreText = traduireScore(scoreInt);

                    // D. On prépare la réponse à renvoyer
                    byte[] reponseBytes = scoreText.getBytes();
                    exchange.sendResponseHeaders(200, reponseBytes.length);

                    // E. On envoie la réponse et on ferme la connexion
                    OutputStream os = exchange.getResponseBody();
                    os.write(reponseBytes);
                    os.close();
                } else {
                    // Si ce n'est pas une requête POST, on renvoie une erreur 405
                    exchange.sendResponseHeaders(405, -1);
                }
            }
        });

        // 3. Démarrage effectif du serveur
        System.out.println("Service de validation démarré sur le port 8080 avec Zxcvbn...");
        server.start();
    }

    // Méthode simple pour transformer le chiffre de 0 à 4 en texte compréhensible
    private static String traduireScore(int score) {
        return switch (score) {
            case 0 -> "Très faible";
            case 1 -> "Faible";
            case 2 -> "Moyen";
            case 3 -> "Fort";
            case 4 -> "Très fort";
            default -> "Inconnu";
        }; // Utilisation des Switch Expressions (nouveauté de Java 14+)
    }
}
import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        // Générer un nombre aléatoire entre 1 et 100
        Random random = new Random();
        int nombreMystere = random.nextInt(100) + 1;

        // Scanner pour lire l'entrée de utilisateur
        Scanner scanner = new Scanner(System.in);

        int essais = 10; // nombre d'essais autorisés
        boolean gagne = false;

        System.out.println(" Bienvenue dans le jeu de devinettes !");
        System.out.println("Devine le nombre entre 1 et 100. Tu as 10 essais.");

        // Boucle de jeu
        while (essais > 0) {

            System.out.println("\nIl te reste " + essais + " essai(s).");
            System.out.print("Entre ton nombre : ");

            int proposition = scanner.nextInt();

            if (proposition == nombreMystere) {
                System.out.println(" Bravo ! Tu as trouvé le bon nombre !");
                gagne = true;
                break;
            }
            else if (proposition < nombreMystere) {
                System.out.println(" C'est plus grand !");
            }
            else {
                System.out.println(" C'est plus petit !");
            }

            essais--; // on enlève un essai
        }

        if (!gagne) {
            System.out.println("\n Tu as perdu ! Le nombre était : " + nombreMystere);
        }

        scanner.close();
    }
}
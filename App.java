import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

class App {
    public static void main(String[] args) {
        InputStreamReader in = new InputStreamReader(System.in);
        BufferedReader key = new BufferedReader(in);

        String player1Name = "Gino";
        String player2Name = "Nino";

        String answer;

        int deckSize = 5;
        int rounds = 5;

        Random random = new Random();
        boolean shouldContinue = true;
        boolean shouldPlay;
        String anotherRound = "";
        int player1Score;
        int player2Score;
        StringBuilder sb = new StringBuilder();

        do {
            System.out.println("---> Benvenuto in Card Duel <---");
            System.out.println("Nome del primo giocatore: ");
            try {
                player1Name = key.readLine();
            } catch (IOException e) {
                // TODO: richiedere nome
                e.printStackTrace();
            }
            System.out.println("Nome del secondo giocatore: ");
            try {
                player2Name = key.readLine();
            } catch (IOException e) {
                // TODO: richiedere nome
                e.printStackTrace();
            }
            sb.setLength(0);
            sb.append("Round;Giocatore1;Carta1;Attacco1;Giocatore2;Carta2;Attacco2;VincitoreRound\n");

            try {
                // Creazione dei mazzi
                Card[] cardPool = {
                        new Card("Drago di Cenere", 85, "Fuoco"),
                        new Card("Golem di Muschio", 60, "Terra"),
                        new Card("Sirena degli Abissi", 45, "Acqua"),
                        new Card("Spettro del Vento", 72, "Aria"),
                        new Card("Paladino Solare", 94, "Luce"),
                        new Card("Ombra Notturna", 68, "Oscurità"),
                        new Card("Fenice Scarlatta", 91, "Fuoco"),
                        new Card("Spirito della Foresta", 32, "Terra"),
                        new Card("Kraken Minore", 79, "Acqua"),
                        new Card("Aquila della Tempesta", 64, "Aria"),
                        new Card("Angelo Custode", 50, "Luce"),
                        new Card("Cavaliere d'Ossidiana", 88, "Oscurità"),
                        new Card("Salamandra Lavica", 38, "Fuoco"),
                        new Card("Gigante di Granito", 82, "Terra"),
                        new Card("Elementale di Ghiaccio", 74, "Acqua"),
                        new Card("Silfide Danzante", 25, "Aria"),
                        new Card("Arcangelo della Fiamma", 98, "Luce"),
                        new Card("Negromante Silente", 55, "Oscurità"),
                        new Card("Cane Infernale", 63, "Fuoco"),
                        new Card("Druido della Quercia", 41, "Terra"),
                        new Card("Leviatano Dormente", 95, "Acqua"),
                        new Card("Grifone Alato", 76, "Aria"),
                        new Card("Sacerdote dell'Alba", 29, "Luce"),
                        new Card("Pipistrello Vampiro", 18, "Oscurità"),
                        new Card("Mago del Magma", 71, "Fuoco"),
                        new Card("Basilisico delle Caverne", 66, "Terra"),
                        new Card("Ninfa della Pioggia", 14, "Acqua"),
                        new Card("Demone del Tornado", 84, "Aria"),
                        new Card("Unicorno Radioso", 77, "Luce"),
                        new Card("Demone del Vuoto", 99, "Oscurità"),
                        new Card("Folletto della Brace", 12, "Fuoco"),
                        new Card("Trent Antico", 87, "Terra"),
                        new Card("Squalo Fantasma", 58, "Acqua"),
                        new Card("Arpia Urlante", 47, "Aria"),
                        new Card("Sentinella d'Oro", 62, "Luce"),
                        new Card("Mietitore d'Anime", 92, "Oscurità"),
                        new Card("Efreet del Deserto", 73, "Fuoco"),
                        new Card("Scorpione di Pietra", 44, "Terra"),
                        new Card("Tartaruga Isola", 81, "Acqua"),
                        new Card("Valkiria dei Cieli", 89, "Aria"),
                        new Card("Lupo Astrale", 53, "Luce"),
                        new Card("Strega della Palude", 49, "Oscurità"),
                        new Card("Bomba Umana", 35, "Fuoco"),
                        new Card("Verme delle Sabbie", 69, "Terra"),
                        new Card("Idra di Corallo", 83, "Acqua"),
                        new Card("Ciclone Vivente", 61, "Aria"),
                        new Card("Golem di Cristallo", 75, "Luce"),
                        new Card("Ratto della Peste", 7, "Oscurità"),
                        new Card("Cacciatore di Draghi", 86, "Fuoco"),
                        new Card("Orco della Montagna", 54, "Terra"),
                        new Card("Medusa Elettrica", 31, "Acqua"),
                        new Card("Falco Pellegrino", 22, "Aria"),
                        new Card("Faro Vivente", 19, "Luce"),
                        new Card("Scheletro Guerriero", 28, "Oscurità"),
                        new Card("Vulcano Risvegliato", 100, "Fuoco"),
                        new Card("Talpa Scavatrice", 15, "Terra"),
                        new Card("Tritone Esploratore", 39, "Acqua"),
                        new Card("Gatto Alato", 11, "Aria"),
                        new Card("Sfinge Enigmatica", 78, "Luce"),
                        new Card("Signore delle Tenebre", 97, "Oscurità")
                };

                // Creazione primo mazzo che ammette anche carte duplicate
                Deck deck1 = new Deck(deckSize);
                for (int i = 0; i < deckSize; i++) {
                    int randomCardIndex = random.nextInt(cardPool.length);
                    // attingo da cardPool con un indice casuale
                    deck1.addCard(cardPool[randomCardIndex]);
                }
                // Creazione secondo mazzo
                Card[] initialCards = {
                        // attingo da cardPool con un indice casuale
                        cardPool[random.nextInt(cardPool.length)],
                        cardPool[random.nextInt(cardPool.length)],
                        cardPool[random.nextInt(cardPool.length)],
                        cardPool[random.nextInt(cardPool.length)],
                        cardPool[random.nextInt(cardPool.length)]
                };

                Deck deck2 = new Deck(initialCards, 5);

                // Mostro mazzi e attacco medio
                System.out.println("=== Deck 1 di : " + player1Name + " ===");
                deck1.printDeck();
                System.out.println("toString: " + deck1);
                System.out.println("Carte nel mazzo: " + deck1.getNumberOfCards());
                System.out.printf("Attacco medio: %.2f%n", deck1.getAverageAttack());
                System.out.println("=== Deck 2 di : " + player2Name + " ===");
                deck2.printDeck();
                System.out.println("toString: " + deck2);
                System.out.println("Carte nel mazzo: " + deck2.getNumberOfCards());
                System.out.printf("Attacco medio: %.2f%n", deck2.getAverageAttack());

                // PARTITA
                int i = 0;
                player1Score = 0;
                player2Score = 0;
                shouldPlay = true;

                do {
                    System.out.println(" ||| Round " + (i + 1) + " |||");

                    String roundWinner = "Pareggio";
                    if (deck1.getCard(i).getAttack() > deck2.getCard(i).getAttack()) {
                        player1Score++;
                        roundWinner = player1Name;
                        System.out.println("---> " + player1Name + " vince il round ");
                    } else if (deck1.getCard(i).getAttack() < deck2.getCard(i).getAttack()) {
                        System.out.println("---> " + player2Name + " vince il round ");
                        player2Score++;
                        roundWinner = player2Name;
                    }

                    // Carte giocate
                    System.out.println("=== Deck 1 Card " + (i + 1) + " " + player1Name);
                    System.out.println(deck1.getCard(i));
                    System.out.println("=== Deck 2 Card " + (i + 1) + " " + player2Name);
                    System.out.println(deck2.getCard(i));
                    if (i < 4) {
                        System.out.println("Giocare un altro round ? Si No");
                        try {
                            anotherRound = key.readLine();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }

                        shouldPlay = !anotherRound.toLowerCase().equals("no");

                    }

                    // "Round;Giocatore1;Carta1;Attacco1;Giocatore2;Carta2;Attacco2;VincitoreRound"
                    sb.append((i + 1) + ";" + player1Name + ";" + deck1.getCard(i).getName() + ";"
                            + deck1.getCard(i).getAttack() + ";");
                    sb.append(player2Name + ";" + deck2.getCard(i).getName() + ";" + deck2.getCard(i).getAttack() + ";"
                            + roundWinner + "\n");

                    i++;
                } while (shouldPlay && i < 5);
                if (player1Score > player2Score) {
                    System.out.println("+++ " + player1Name + " vince la partita con: " + player1Score + " punti");
                } else if (player2Score > player1Score) {
                    System.out.println("+++ " + player2Name + " vince la partita con: " + player2Score + " punti");
                } else {
                    System.out.println("+++ Pareggio con: " + player2Score + " punti");

                }

                // Salvataggio dello storico a fine partita
                try (BufferedWriter writer = new BufferedWriter(new FileWriter("storico_duello.csv"))) {
                    writer.write(sb.toString());
                    System.out.println("Storico salvato in storico_duello.csv");
                }
            } catch (IOException e) {
                System.out.println("Errore nel salvataggio dello storico: " + e.getMessage());
            }
            System.out.println("Vuoi fare un'altra partita ? Si No");
            try {
                answer = key.readLine();
                if (answer.toLowerCase().equals("no")) {
                    shouldContinue = false;
                }
            } catch (IOException e) {
                // TODO: se si genera un'eccezione fermo il game
                shouldContinue = false;
                e.printStackTrace();
            }

        } while (shouldContinue);
    }
}
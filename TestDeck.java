import java.util.Random;

class TestDeck {
    public static void main(String[] args) {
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

        // 1. Creazione mazzo casuale senza duplicati

        int deckSize = 5;
        Deck deck1 = new Deck(deckSize);
        Random random = new Random();
        boolean[] used = new boolean[cardPool.length];

        int added = 0;
        while (added < deckSize && added < cardPool.length) {
            int randomCardIndex = random.nextInt(cardPool.length);
            if (!used[randomCardIndex]) {
                used[randomCardIndex] = true;
                deck1.addCard(cardPool[randomCardIndex]);
                added++;
            }
        }

        System.out.println("=== Deck 1 (casuale) ===");
        deck1.printDeck();
        System.out.println("toString: " + deck1.toString());
        System.out.println("Carte nel mazzo: " + deck1.getNumberOfCards());
        System.out.printf("Attacco medio: %.2f%n", deck1.getAverageAttack());

        // 2. Casi limite su addCard (mazzo pieno e carta null)
        System.out.println("\n=== Test casi limite addCard ===");
        System.out.println("Aggiunta a mazzo pieno (atteso false): " + deck1.addCard(cardPool[0]));
        System.out.println("Aggiunta carta null (atteso false): " + deck1.addCard(null));

        // 3. Test drawCard
        System.out.println("\n=== Test drawCard ===");
        Card drawn = deck1.drawCard();
        System.out.println("Carta pescata: " + drawn);
        System.out.println("Carte rimanenti: " + deck1.getNumberOfCards());
        System.out.printf("Nuovo attacco medio: %.2f%n", deck1.getAverageAttack());

        // 4. Test secondo costruttore Deck(Card[], int)
        System.out.println("\n=== Deck 2 (costruttore con array iniziale) ===");
        Card[] initialCards = { cardPool[0], null, cardPool[1], cardPool[2], cardPool[3] };
        Deck deck2 = new Deck(initialCards, 3);
        deck2.printDeck();
        System.out.printf("Attacco medio Deck 2: %.2f%n", deck2.getAverageAttack());

        // 5. Test mazzo vuoto
        System.out.println("\n=== Deck 3 (mazzo vuoto) ===");
        Deck emptyDeck = new Deck(3);
        emptyDeck.printDeck();
        System.out.println("Pesca da mazzo vuoto (atteso null): " + emptyDeck.drawCard());
        System.out.printf("Attacco medio mazzo vuoto (atteso 0.00): %.2f%n", emptyDeck.getAverageAttack());
    }
}

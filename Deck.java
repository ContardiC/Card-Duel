class Deck {
    private Card[] cards;
    private int numberOfCards;

    public Deck(int maxCards) {
        this.cards = new Card[maxCards];
        this.numberOfCards = 0;
    }

    public Deck(Card[] initialCards, int maxCards) {
        this(maxCards);
        if (initialCards != null) {
            for (int i = 0; i < initialCards.length && numberOfCards < this.cards.length; i++) {
                addCard(initialCards[i]);
            }
        }
    }

    public int getNumberOfCards() {
        return numberOfCards;
    }

    public boolean addCard(Card card) {
        if (card == null || numberOfCards >= cards.length) {
            return false;
        }
        cards[numberOfCards] = card;
        numberOfCards++;
        return true;
    }

    public Card drawCard() {
        if (numberOfCards == 0) {
            return null;
        }
        numberOfCards--;
        Card drawn = cards[numberOfCards];
        cards[numberOfCards] = null;
        return drawn;
    }

    public Card getCard(int index) {
        if (0 <= index && index < numberOfCards) {
            return cards[index];
        }
        return null;
    }

    public double getAverageAttack() {
        if (numberOfCards == 0) {
            return 0.0;
        }
        int sum = 0;
        for (int i = 0; i < numberOfCards; i++) {
            sum += cards[i].getAttack();
        }
        return (double) sum / numberOfCards;
    }

    public void printDeck() {
        if (numberOfCards == 0) {
            System.out.println("Il mazzo è vuoto.");
        } else {
            for (int i = 0; i < numberOfCards; i++) {
                System.out.println((i + 1) + ". " + cards[i]);
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Deck [numberOfCards=" + numberOfCards + ", cards=[");
        for (int i = 0; i < numberOfCards; i++) {
            sb.append(cards[i].toString());
            if (i < numberOfCards - 1) {
                sb.append(", ");
            }
        }
        sb.append("]]");
        return sb.toString();
    }
}

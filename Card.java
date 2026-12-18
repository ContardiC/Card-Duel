class Card {
    private String name;
    private int attack;
    private String element;
    
    public Card(String name, int attack, String element) {
        this.name = name;
        if (attack < 1 || attack > 100) {
            attack = 1;
        } else {
            this.attack = attack;
        }
        this.element = element;
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public String getElement() {
        return element;
    }

    public void setElement(String element) {
        this.element = element;
    }

    @Override
    public String toString() {
        return "Card [name=" + name + ", attack=" + attack + ", element=" + element + "]";
    }

}
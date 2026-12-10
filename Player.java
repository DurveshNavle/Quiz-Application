public class Player {

    private String name;
    private int score;

    // Constructor
    public Player(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void displayDetails() {
        System.out.println("Player: " + name);
        System.out.println("Score: " + score);
    }
}

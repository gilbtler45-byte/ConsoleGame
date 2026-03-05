import java.util.Random;
import java.util.Scanner;

public class Monster {
    protected final int x;
    protected final int y;
    protected final String image;
    protected final int difficulty;

    protected final Random r = new Random();
    private boolean dead = false;

    public Monster(int x, int y, String image, int difficulty) {
        this.x = x;
        this.y = y;
        this.image = image;
        this.difficulty = difficulty;
    }

    public boolean taskMonster(Scanner sc) {
        int max = difficulty * 100;

        int a = r.nextInt(max);
        int b = r.nextInt(max);
        int trueAnswer = a + b;

        System.out.println("Реши пример: " + a + " + " + b + " = ?");
        int ans = readInt(sc);

        if (ans == trueAnswer) {
            System.out.println("Верно! Ты победил монстра");
            return true;
        }
        System.out.println("Ты проиграл эту битву!");
        return false;
    }

    protected int readInt(Scanner sc) {
        while (!sc.hasNextInt()) sc.next();
        return sc.nextInt();
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public String getImage() { return image; }

    public boolean isDead() { return dead; }
    public void setDead(boolean dead) { this.dead = dead; }
}

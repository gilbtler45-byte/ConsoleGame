import java.util.Scanner;

public class BigMonster extends Monster {

    public BigMonster(int x, int y, String image, int difficulty) {
        super(x, y, image, difficulty);
    }

    @Override
    public boolean taskMonster(Scanner sc) {
        // если сложность 1 — пусть будет как у обычного
        if (difficulty == 1) return super.taskMonster(sc);

        int a = randInRange(10 * (difficulty - 1), 10 * difficulty);
        int b = randInRange(10 * (difficulty - 1), 10 * difficulty);
        int c = randInRange(100 * (difficulty - 1), 100 * difficulty);

        int trueAnswer = a * b - c;

        System.out.println("Реши пример: " + a + " * " + b + " - " + c + " = ?");
        int ans = readInt(sc);

        if (ans == trueAnswer) {
            System.out.println("Верно! Ты победил большого монстра");
            return true;
        }
        System.out.println("Ты проиграл эту битву!");
        return false;
    }

    private int randInRange(int fromInclusive, int toExclusive) {
        int bound = Math.max(1, toExclusive - fromInclusive);
        return fromInclusive + r.nextInt(bound);
    }
}
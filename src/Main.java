import java.util.Random;
import java.util.Scanner;

public class Main {

    static final int SIZE = 5;
    static final int CELL_WIDTH = 4;

    static final String PERSON_IMG = "🧙";
    static final String MONSTER_IMG = "🧟";
    static final String BIG_MONSTER_IMG = "👹";
    static final String CASTLE_IMG = "🏰";
    static final String EMPTY = "";

    static final Scanner scanner = new Scanner(System.in);
    static final Random random = new Random();

    public static void main(String[] args) {

        System.out.println("Привет! Ты готов начать играть в игру? (Напиши: ДА или НЕТ)");
        String answer = scanner.nextLine().trim().toUpperCase();

        if (!answer.equals("ДА")) {
            if (answer.equals("НЕТ")) System.out.println("Жаль, приходи еще!");
            else System.out.println("Данные введены некорректно");
            return;
        }

        int difficulty = readIntInRange(scanner, 1, 5, "Выбери сложность игры (от 1 до 5): ");


        String[][] board = new String[SIZE][SIZE];
        fillBoard(board);


        Person person = new Person(1 + SIZE / 2, 1 + SIZE / 2, 3, PERSON_IMG);


        int castleY = 1;
        int castleX = 1 + random.nextInt(SIZE);
        while (castleX == person.getX() && castleY == person.getY()) {
            castleX = 1 + random.nextInt(SIZE);
        }

        board[castleY - 1][castleX - 1] = CASTLE_IMG;
        board[person.getY() - 1][person.getX() - 1] = person.getImage();


        int monstersCount = SIZE * SIZE - SIZE - 1; // как у тебя было
        Monster[] monsters = placeMonsters(board, monstersCount, person, castleX, castleY, difficulty);

        int step = 1;

        while (person.isAlive()) {

            System.out.println();
            System.out.println("Ход: " + step + " | Жизни: " + person.getLives() + " " + person.getImage());
            drawBoard(board);

            System.out.println("Введи координаты хода x y (например: 3 2)");
            int x = readInt(scanner);
            int y = readInt(scanner);

            if (x < 1 || x > SIZE || y < 1 || y > SIZE) continue;
            if (!person.isMoveCorrect(x, y)) continue;

            String target = board[y - 1][x - 1];


            if (target.equals(EMPTY)) {
                movePerson(board, person, x, y);
                step++;
                continue;
            }


            if (target.equals(CASTLE_IMG)) {
                movePerson(board, person, x, y);
                System.out.println("Ты дошёл до замка! Победа! Ходов: " + (step));
                return;
            }


            Monster met = findMonsterAt(monsters, x, y);
            if (met != null) {
                System.out.println("Монстр! Решите задачу.");
                boolean win = met.taskMonster(scanner);

                if (win) {

                    board[y - 1][x - 1] = EMPTY;
                    met.setDead(true);

                    movePerson(board, person, x, y);
                    step++;
                } else {
                    person.decreaseLife();
                }
            }
        }

        System.out.println("Закончились жизни. Итог: ходов = " + (step - 1));
    }



    static Monster findMonsterAt(Monster[] monsters, int x, int y) {
        for (Monster m : monsters) {
            if (m != null && !m.isDead() && m.getX() == x && m.getY() == y) return m;
        }
        return null;
    }

    static Monster[] placeMonsters(String[][] board, int count, Person person, int castleX, int castleY, int difficulty) {
        Monster[] arr = new Monster[count];
        int placed = 0;

        while (placed < count) {
            int x = 1 + random.nextInt(SIZE);
            int y = 1 + random.nextInt(SIZE);

            if ((x == person.getX() && y == person.getY()) || (x == castleX && y == castleY)) continue;
            if (!board[y - 1][x - 1].equals(EMPTY)) continue;

            Monster m = random.nextBoolean()
                    ? new Monster(x, y, MONSTER_IMG, difficulty)
                    : new BigMonster(x, y, BIG_MONSTER_IMG, difficulty);

            board[y - 1][x - 1] = m.getImage();
            arr[placed] = m;
            placed++;
        }

        return arr;
    }



    static void movePerson(String[][] board, Person person, int newX, int newY) {
        board[person.getY() - 1][person.getX() - 1] = EMPTY;
        person.move(newX, newY);
        board[person.getY() - 1][person.getX() - 1] = person.getImage();
    }



    static void drawBoard(String[][] board) {
        String wall = buildWall();
        for (int y = 0; y < SIZE; y++) {
            System.out.println(wall);
            for (int x = 0; x < SIZE; x++) {
                System.out.print("|" + pad(board[y][x]));
            }
            System.out.println("|");
        }
        System.out.println(wall);
    }

    static String buildWall() {
        StringBuilder sb = new StringBuilder("+");
        for (int i = 0; i < SIZE; i++) sb.append(repeat("-", CELL_WIDTH)).append("+");
        return sb.toString();
    }

    static String pad(String s) {
        if (s == null) s = "";
        int len = s.codePointCount(0, s.length());
        int spaces = CELL_WIDTH - len;
        if (spaces < 0) spaces = 0;
        return s + repeat(" ", spaces);
    }

    static String repeat(String s, int n) {
        return s.repeat(Math.max(0, n));
    }

    static void fillBoard(String[][] board) {
        for (int y = 0; y < SIZE; y++)
            for (int x = 0; x < SIZE; x++)
                board[y][x] = EMPTY;
    }



    static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) sc.next();
        return sc.nextInt();
    }

    static int readIntInRange(Scanner sc, int min, int max, String prompt) {
        while (true) {
            System.out.print(prompt);
            int val = readInt(sc);
            if (val >= min && val <= max) return val;
            System.out.println("Некорректно. Введите число от " + min + " до " + max + ".");
        }
    }
}

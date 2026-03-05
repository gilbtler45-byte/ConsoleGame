public class Person {
    private int x;
    private int y;
    private int lives;
    private String image;

    public Person(int x, int y, int lives, String image) {
        this.x = x;
        this.y = y;
        this.lives = lives;
        this.image = image;
    }

    public void move(int newX, int newY) {
        this.x = newX;
        this.y = newY;
    }

    public boolean isMoveCorrect(int newX, int newY) {
        return (this.x == newX && Math.abs(this.y - newY) == 1)
                || (this.y == newY && Math.abs(this.x - newX) == 1);
    }

    public void decreaseLife() {
        if (lives > 0) lives--;
    }

    public boolean isAlive() {
        return lives > 0;
    }

    public int getLives() {
        return lives;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}


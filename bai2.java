class Rectangle {
    private int length;
    private int width;

    public Rectangle() {
        this.length = 0;
        this.width = 0;
    }

    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getLength() {
        return length;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getWidth() {
        return width;
    }

    public int getArea() {
        return length * width;
    }

    public String toString() {
        return "Rectangle[length=" + length + ", width=" + width + "]";
    }
}
public class Main {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(5, 3);

        System.out.println(r1.toString());
        System.out.println(r2.toString());
        System.out.println(r2.getArea());
    }
}

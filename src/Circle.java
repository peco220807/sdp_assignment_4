public class Circle extends Shape {

    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }
    public void setRadius(int r) {
        this.radius = r;
    }

    private int x;
    private int y;
    private int radius;

    public Circle(int radius, int x, int y, DrawAPI api) {
        super(api);
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    @Override
    public void draw() {
        drawAPI.drawCircle(radius, x, y);
    }
}
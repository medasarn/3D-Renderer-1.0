public class Vector2D {
    public int x;
    public int y;
    public Vector2D(int x, int y){
        this.x = x;
        this.y = y;
    }
    public void printString(){
        System.err.println(String.valueOf(x) + " " + String.valueOf(y));
    }
}

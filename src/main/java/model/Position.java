package model;

public class Position {
    private int x;
    private int y;

    public Position (int x,int y){
        this.x=x;
        this.y=y;
    }

    public boolean equals(Position pos) {
        return pos.x == this.x && pos.y == this.y;
    }

    public int getX () {
        return x;
    }
    public int getY () {
        return y;
    }

    void setX(int x) {
        this.x = x;
    }

    void setY (int y) {
        this.y = y;
    }

}

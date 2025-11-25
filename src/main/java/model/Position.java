package model;

public class Position {
    private int x;
    private int y;

    Position (int x,int y){
        this.x=x;
        this.y=y;
    }

    public boolean equals(Position pos) {
        return pos.x == this.x && pos.y == this.y;
    }

    int get_x () {
        return x;
    }
    int get_y () {
        return y;
    }

    void set_x (int x) {
        this.x = x;
    }

    void set_y (int y) {
        this.y = y;
    }

}

package com.aor.towerdefense.model;

public abstract class Element {
    protected Position position;

    public Element(Position position) {
        this.position = position;
    }

    public Element(int x, int y) {
        this.position = new Position(x, y);
    }

    public int getX() {
        return position.getX();
    }

    public int getY() {
        return position.getY();
    }

    public Position getPosition() {
        return position;
    }

    protected void setPosition(Position position) {
        this.position = position;
    }
}

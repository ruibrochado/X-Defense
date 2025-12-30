package com.aor.towerdefense.model.map.route;

import com.aor.towerdefense.model.Position;

import java.util.ArrayList;
import java.util.List;

public abstract class Route {
    //caminho completo com todos os pontos
    private List<Position> fullPath = null;

    protected abstract List<Position> defineReferencePoints();

    //gera o caminho completo
    public List<Position> getFullPath() {
        // usa o caminho completo se já foi criado
        if (fullPath != null) {
            return fullPath;
        }

        fullPath = new ArrayList<>();
        List<Position> refPoints = defineReferencePoints();
        //adiciona o primeiro ponto
        if (!refPoints.isEmpty()) {
            fullPath.add(refPoints.getFirst());
        }

        // itera por todos os pontos-chave e adiciona os segmentos entre eles
        for (int i = 0; i < refPoints.size() - 1; i++) {
            Position start = refPoints.get(i);
            Position end = refPoints.get(i + 1);

            List<Position> segment = connectPoints(start, end);
            fullPath.addAll(segment);
        }

        return fullPath;
    }

    private List<Position> connectPoints(Position p1, Position p2) {
        List<Position> segment = new ArrayList<>();

        // retorna 1 se p2>p1, -1 se p2<p1 e 0 se p2=p1
        int dx = Integer.compare(p2.getX(), p1.getX());
        int dy = Integer.compare(p2.getY(), p1.getY());

        int currX = p1.getX();
        int currY = p1.getY();

        // adiciona todos os pontos até chegar a p2
        while (currX != p2.getX() || currY != p2.getY()) {

            currX += dx;
            currY += dy;

            // cria a nova posição e adiciona à lista
            segment.add(new Position(currX, currY));
        }

        return segment;
    }
}

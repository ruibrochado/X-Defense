package model.map;

import model.Position;

import java.util.ArrayList;
import java.util.List;

public class LevelOneRoute {

    // pontos-chave (cantos) identificados à mão
    private static final List<Position> REFERENCE_POINTS = List.of(
            new Position(1, 30),
            new Position(61, 30),
            new Position(61, 29),
            new Position(66, 29),
            new Position(66, 28),
            new Position(67, 28),
            new Position(67, 21),
            new Position(66, 21),
            new Position(66, 20),
            new Position(65, 20),
            new Position(65, 19),
            new Position(57, 19),
            new Position(57, 18),
            new Position(8, 18),
            new Position(8, 17),
            new Position(7, 17),
            new Position(7, 16),
            new Position(6, 16),
            new Position(6, 8),
            new Position(7, 8),
            new Position(7, 7),
            new Position(9, 7),
            new Position(9, 6),
            new Position(12, 6),
            new Position(12, 5),
            new Position(66, 5),
            new Position(66, 4),
            new Position(73, 4)
    );

    //caminho completo com todos os pontos
    private static List<Position> fullPath = null;

    //gera o caminho completo
    public static List<Position> getFullPath() {
        // usa o caminho completo se já foi criado
        if (fullPath != null) {
            return fullPath;
        }

        fullPath = new ArrayList<>();

        //adiciona o primeiro ponto
        if (!REFERENCE_POINTS.isEmpty()) {
            fullPath.add(REFERENCE_POINTS.get(0));
        }

        // itera por todos os pontos-chave e adiciona os segmentos entre eles
        for (int i = 0; i < REFERENCE_POINTS.size() - 1; i++) {
            Position start = REFERENCE_POINTS.get(i);
            Position end = REFERENCE_POINTS.get(i + 1);

            List<Position> segment = connectPoints(start, end);
            fullPath.addAll(segment);
        }

        return fullPath;
    }

    private static List<Position> connectPoints(Position p1, Position p2) {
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

package Trixit;

import java.util.*;

public class Board {
    private int size;
    private List<Tile> tile;

    private final Map<Integer, List<Integer>> connections = Map.of(
            0, List.of(1, 2, 3),
            1, List.of(0, 4),
            2, List.of(0, 5),
            3, List.of(0, 7),
            4, List.of(1, 6),
            5, List.of(2, 6),
            6, List.of(4, 5),
            7, List.of(3)
    );

    public Board() {
        tile = List.of(
                new StartTile(0, false, 0, "S", "Entrada"),
                new StarTile(1, false, 1, "★", "Estrela"),
                new TrapTile(2, false, 2, "!", "Armadilha"),
                new NormalTile(3, false, 3, ".", "Casa 3"),
                new AttackTile(4, false, 4, "?", "Ataque"),
                new HelpTile(5, false, 5, "*", "Ajuda"),
                new ExitTile(6, false, 6, "E", "Saída"),
                new NormalTile(7, false, 7, ".", "Beco sem saída")
                );
        size = tile.size();

    }

    public Tile getTileAt(int position) {
        return tile.get(position);
    }

    public List<Integer> getNeighbours(int position) {
        return connections.getOrDefault(position, List.of());
    }

    //Tentar ligar duas casas nos dois sentidos
    private void connect(Map<Integer, List<Integer>> map, int a, int b)
    {
        map.computeIfAbsent(a, k->new ArrayList<>()).add(b);
        map.computeIfAbsent(a, k->new ArrayList<>()).add(a);

    }

    //Para não atravessar paredes
//
//    < >//Para não atravessar paredes
//    //Se o jogador estiver a um passo da vitória, obriga-o a obter o número necessário para ganhar
//    public Set<Integer> getPossibleSteps(int from, int steps)
//    {
//        Set<Integer> visited= new HashSet<>();
//        List<Integer> line= List.of(from);
//
//        for(int i= 0; i<steps; i++)
//        {
//            int distance= i+1;
//            List<Integer> next= new ArrayList<>();
//            for(int pos: line)
//            {
//                for(int n: getNeighbours(pos))
//                {
//                    boolean isExit= getTileAt(n) instanceof ExitTile;
//                    if(isExit && distance!=steps) {
//                        continue;
//                    }
//                        if(visited.add(n))
//                        {
//                            next.add(n);
//                        }
//                    }
//                }
//            line=next;
//        }
//        visited.remove(from);
//                return visited;
//    }</>
    //region Getters e Setters
    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public List<Tile> getTile() {
        return tile;
    }

    public void setTile(List<Tile> tile) {
        this.tile = tile;
    }
    //endregion
}

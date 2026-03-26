import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        In in = new In("data/entrada.txt");
        Graph G = new Graph(in);

        StdOut.println("Respostas Esperadas:\n");

        // Lista de adjacencia
        StdOut.println("Lista de adjacencia:");
        for (int v = 0; v < G.V(); v++) {
            StdOut.print(v + ": ");
            for (int w : G.adj(v)) {
                StdOut.print(w + " ");
            }
            StdOut.println();
        }
        StdOut.println();

        // Componentes conexas
        CC cc = new CC(G);
        int m = cc.count();
        StdOut.println("Componentes conexas: " + m);

        Queue<Integer>[] components = (Queue<Integer>[]) new LinkedList[m];
        for (int i = 0; i < m; i++) {
            components[i] = new LinkedList<Integer>();
        }
        for (int v = 0; v < G.V(); v++) {
            components[cc.id(v)].add(v);
        }

        for (int i = 0; i < m; i++) {
            StdOut.print("Vertices da componente " + i + ": ");
            for (int v : components[i]) {
                StdOut.print(v + " ");
            }
            StdOut.println();
        }
        StdOut.println();


        BreadthFirstPaths bfs = new BreadthFirstPaths(G, 0);
        int destino = 8;
        if (bfs.hasPathTo(destino)) {
            StdOut.println("Distancia minima entre as posicoes (0,0) e (2,2): " + bfs.distTo(destino));
        } else {
            StdOut.println("Distancia minima entre as posicoes (0,0) e (2,2): Nao ha caminho possivel.");
        }
        StdOut.println();

        // Verifica ciclos
        Cycle cycle = new Cycle(G);
        StdOut.println("O grafo possui ciclo: " + (cycle.hasCycle() ? "Sim" : "Nao"));

        if (cycle.hasCycle()) {
            StdOut.print("Um ciclo encontrado: ");
            for (int v : cycle.cycle()) {
                StdOut.print(v + " ");
            }
            StdOut.println();
        }
        StdOut.println();

        // Complexidade
        StdOut.println("Analise de complexidade do algoritmo de deteccao de ciclo (DFS):");
        StdOut.println(
                "- Tempo: O(V + E), pois o algoritmo de Busca em Profundidade visita cada vertice e cada aresta no maximo uma vez.");
        StdOut.println(
                "- Espaco: O(V), devido ao uso dos vetores auxiliares (marked e edgeTo) proporcionais ao numero de vertices, alem da pilha de chamadas da recursao.");
    }
}
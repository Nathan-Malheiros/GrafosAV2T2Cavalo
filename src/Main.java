import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        In in = new In("data/entrada.txt");
        Graph G = new Graph(in);

        System.out.println("Respostas Esperadas:\n");

        // 1. Lista de adjacência
        System.out.println("Lista de adjacência:");
        for (int v = 0; v < G.V(); v++) {
            System.out.print(v + ": ");
            for (int w : G.adj(v)) {
                System.out.print(w + " ");
            }
            System.out.println();
        }
        System.out.println();

        // 2. Componentes conexas
        CC cc = new CC(G);
        int m = cc.count();
        System.out.println("Componentes conexas: " + m);

 
        ArrayList<ArrayList<Integer>> components = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            components.add(new ArrayList<>());
        }

        for (int v = 0; v < G.V(); v++) {
            components.get(cc.id(v)).add(v);
        }

        for (int i = 0; i < m; i++) {
            System.out.print("Vértices da componente " + i + ": ");
            for (int v : components.get(i)) {
                System.out.print(v + " ");
            }
            System.out.println();
        }
        System.out.println();


        BreadthFirstPaths bfs = new BreadthFirstPaths(G, 0);
        int destino = 8;

        System.out.print("Distância mínima entre as posições (0,0) e (2,2): ");
        if (bfs.hasPathTo(destino)) {
            System.out.println(bfs.distTo(destino));
        } else {
            System.out.println("Não há caminho possível.");
        }
        System.out.println();

        
        Cycle cycle = new Cycle(G);
        System.out.print("O grafo possui ciclo: ");

        if (cycle.hasCycle()) {
            System.out.println("Sim");
            System.out.print("Um ciclo encontrado: ");
            for (int v : cycle.cycle()) {
                System.out.print(v + " ");
            }
            System.out.println();
        } else {
            System.out.println("Não");
        }
        System.out.println();


        System.out.println("Análise de complexidade do algoritmo de detecção de ciclo (DFS):");
        System.out.println(
                "- Tempo: O(V + E), pois o algoritmo de Busca em Profundidade visita cada vértice e cada aresta no máximo uma vez.");
        System.out.println(
                "- Espaço: O(V), devido ao uso dos vetores auxiliares (marked e edgeTo) proporcionais ao número de vértices, além da pilha de chamadas da recursão.");
    }
}
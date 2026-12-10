package ChapterFourteen.Project14_2;


import java.util.Stack;

class Graph
{
    private final int MAX_VERTS = 20;
    private Vertex vertexList[]; // Список вершин
    private int nVerts; // Текущее количество вершин
    private int matrix[][];
    // -------------------------------------------------------------
    public Graph() {// Конструктор
        vertexList = new Vertex[MAX_VERTS];
        nVerts = 0;
        matrix = new int[MAX_VERTS][MAX_VERTS];
        for(int i = 0; i < MAX_VERTS; i++){
            for(int j = 0; j < MAX_VERTS; j++){
                matrix[i][j] = 0;
            }
        }
    }
    // -------------------------------------------------------------
    public void connectivityTable(){
        Stack<Vertex> stack = new Stack<>();
        for (int i = 0; i < nVerts; i++) {
            vertexList[i].wasVisited = true;
            stack.push(vertexList[i]);
            while (!stack.isEmpty()) {
                Vertex v = getAdjUnvisitedVertex(stack.peek());
                if (v == null){
                    stack.pop();
                } else {
                    matrix[i][v.index] = 1;
                    v.wasVisited = true;
                    stack.push(v);
                }
            }
            for (int j = 0; j < MAX_VERTS; j++) {
                if(vertexList[j] != null){
                    vertexList[j].wasVisited = false;
                }
            }
        }
    }
    private Vertex getAdjUnvisitedVertex(Vertex peek) {
        if(peek != null){
            Edge[] edges = peek.getEdges();
            for (int i = 0; i < peek.size; i++) {
                if(edges[i] != null && edges[i].destination.wasVisited == false){
                    return edges[i].destination;
                }
            }
        }
        return null;
    }

    // -------------------------------------------------------------
    public void addVertex(char lab) {
        Vertex vertex = new Vertex(lab, MAX_VERTS);
        vertex.index = nVerts;
        vertexList[nVerts++] = vertex;
    }

    // -------------------------------------------------------------
    public void addEdge(int start, int end, int weight) {
        vertexList[start].insert(new Edge(vertexList[end], weight));
    }

    // -------------------------------------------------------------
    public void displayGraph() {
        for (int i = 0; i < MAX_VERTS; i++) {
            if(vertexList[i] != null) {
                System.out.print(vertexList[i].label + " -> ");
                vertexList[i].displayEdges();
            }
        }
    }
    // -------------------------------------------------------------
    public void matrixOutput( ){
        System.out.println("-------------------------------------------------------------");
        System.out.print("  ");
        for (int i = 0; i < nVerts; i++) {
            System.out.print(vertexList[i].label + "|");
        }
        System.out.println();
        for (int i = 0; i < nVerts; i++) {
            System.out.print(vertexList[i].label + "|");
            for (int j = 0; j < nVerts; j++) {
                {
                    System.out.print(matrix[i][j] + " ");
                }

            }
            System.out.println();
        }
        System.out.println("-------------------------------------------------------------");
    }
    // -------------------------------------------------------------
} // Конец класса Graph
////////////////////////////////////////////////////////////////


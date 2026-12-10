package ChapterFourteen.Project14_2;


import java.util.ArrayList;

class Vertex
{
    public char label; // Метка (например, 'A')
    public Edge[] edge;
    public int size = 0;
    public boolean wasVisited = false;
    public int counter = 0;
    public int index;
    // -------------------------------------------------------------
    public Vertex(char lab, int maxVerts) // Конструктор
    {
        edge = new Edge[maxVerts];
        label = lab;
    }
    // -------------------------------------------------------------
    public Edge getNextEdge() {
        if(counter != size){
            return edge[counter++];
        } else{
            return null;
        }
    }
    // -------------------------------------------------------------
    public void displayEdges()
    {
        for(int i = 0; i < size; i++)
        {
            System.out.print(edge[i].destination.label + "(" + edge[i].weight + ") ");
        }
        System.out.println();
    }
    // -------------------------------------------------------------
    public Edge[]  getEdges() {
        return edge;
    }
    // -------------------------------------------------------------
    public void insert(Edge e){
        edge[size++] = e;
    }
    public Edge remove(){
        return edge[--size];
    }
    // -------------------------------------------------------------
} // Конец класса Vertex
////////////////////////////////////////////////////////////////


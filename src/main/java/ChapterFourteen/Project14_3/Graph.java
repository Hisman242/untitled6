package ChapterFourteen.Project14_3;


class Graph
{
    private final int MAX_VERTS = 20;
    private final int INFINITY = 1000000;
    private Vertex vertexList[]; // Список вершин
    private int adjMat[][]; // Матрица смежности
    private int nVerts; // Текущее количество вершин
    // -------------------------------------------------------------
    public Graph() // Конструктор
    {
        vertexList = new Vertex[MAX_VERTS];

        // Матрица смежности
        adjMat = new int[MAX_VERTS][MAX_VERTS];
        nVerts = 0;

        for(int j = 0; j < MAX_VERTS; j++) // Матрица смежности
            for(int k = 0; k < MAX_VERTS; k++) // заполняется
                adjMat[j][k] = INFINITY; // бесконечными расстояниями

    }

    // -------------------------------------------------------------
    public void addVertex(char lab)
    {
        vertexList[nVerts++] = new Vertex(lab);
    }

    // -------------------------------------------------------------
    public void addEdge(int start, int end, int weight)
    {
        adjMat[start][end] = weight; // (направленный граф)
    }
    // -------------------------------------------------------------
    public void floydsAlgorithm(){//Z-X
        for (int i = 0; i < nVerts; i++) { //	Выбирает пересадку. Сначала проверяем пути через A, затем через B, C, D и E.(Через какую вершину пробуем проехать)
            for (int j = 0; j < nVerts; j++) {//Для выбранной пересадки перебирает все возможные начала пути.(Откуда начинаем)
                if(adjMat[j][i] != INFINITY){//	Проверяет, можем ли мы добраться из начала j до пересадки i. Если путь до неё пока неизвестен, переходим к следующему j.
                    for (int k = 0; k < nVerts; k++) {//Перебирает все возможные концы пути через эту пересадку.(Куда хотим попасть)
                        if(adjMat[j][k] > adjMat[j][i] + adjMat[i][k]){
                            /*
                            adjMat[j][i] — стоимость от начала до пересадки.
                            adjMat[i][k] — стоимость от пересадки до конца.
                            adjMat[j][k] — стоимость пути от начала до конца, которая уже записана в таблице.
                             */
                            adjMat[j][k] =   adjMat[j][i] + adjMat[i][k]; // Присваивание сохраняет новую стоимость в ту же матрицу. Поэтому следующие проходы могут использовать уже найденный участок из нескольких рёбер.
                        }
                    }
                }
            }
        }
        System.out.println("Matrix outputing ->");
        matrixOutput();
    }
    // -------------------------------------------------------------
    public void matrixOutput( ){
        System.out.println("-------------------------------------------------------------");
        System.out.print("    ");
        for (int i = 0; i < nVerts; i++) {
            System.out.print(vertexList[i].label + "|  ");
        }
        System.out.println();
        for (int i = 0; i < nVerts; i++) {
            System.out.print(vertexList[i].label + "| ");
            for (int j = 0; j < nVerts; j++) {
                if(adjMat[i][j] == INFINITY){
                    System.out.print("inf ");
                }else{
                    System.out.print(adjMat[i][j] + "  ");
                }

            }
            System.out.println();
        }
        System.out.println("-------------------------------------------------------------");
    }
    // -------------------------------------------------------------
} // Конец класса Graph
////////////////////////////////////////////////////////////////


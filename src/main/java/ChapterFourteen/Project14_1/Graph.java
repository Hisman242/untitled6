package ChapterFourteen.Project14_1;

class Graph {
    private final int MAX_VERTS = 20; //Вместимость массива
    private final int INFINITY = 1000000;
    private Vertex vertexList[]; // Список вершин
    private int adjMat[][]; // Матрица смежности
    private int nVerts; // Текущее количество вершин
    private int nTree; // Количество вершин в дереве
    private DistPar sPath[]; // Массив данных кратчайших путей
    private int currentVert; // Текущая вершина
    private int startToCurrent; // Расстояние до currentVert
    private int newMatrix[][];
    int vertCount = 0;
    // -------------------------------------------------------------
    public Graph() {
        newMatrix = new int[MAX_VERTS][MAX_VERTS];
        vertexList = new Vertex[MAX_VERTS];
        // Матрица смежности
        adjMat = new int[MAX_VERTS][MAX_VERTS];
        nVerts = 0;
        nTree = 0;
        for(int j = 0; j < MAX_VERTS; j++) // Матрица смежности
            for(int k = 0; k < MAX_VERTS; k++){
                // заполняется
                adjMat[j][k] = INFINITY; // бесконечными расстояниями
                newMatrix[j][k] = INFINITY;
            }


        sPath = new DistPar[MAX_VERTS]; // shortest paths
    }

    public void startAlgorithm(int startVertex){
        vertCount = startVertex;
        for (int i = startVertex; i < nVerts; i++) {
            path(startVertex++);
        }
        matrixOutput();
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
    public void path(int startVertex) // Выбор кратчайших путей
    {
        int startTree = startVertex; // Начиная с вершины 0
        vertexList[startTree].isInTree = true;
        nTree = 1; // Включение в дерево

        // Перемещение строки расстояний из adjMat в sPath
        for(int j = 0; j < nVerts; j++) {
            int tempDist = adjMat[startTree][j];
            sPath[j] = new DistPar(startTree, tempDist);
        }
        // Пока все вершины не окажутся в дереве
        while(nTree < nVerts)
        {
            int indexMin = getMin(); // Получение минимума из sPath
            if (indexMin == -1){
                System.out.println("break");
                break; // построение sPath завершено
            }
            int minDist = sPath[indexMin].distance;

            if(minDist == INFINITY) // Если все расстояния бесконечны
            {                       // или уже находятся в дереве,
                System.out.println("There are unreachable vertices");
                break; // построение sPath завершено
            }
            else
            { // Возврат currentVert
                currentVert = indexMin; // к ближайшей вершине
                startToCurrent = sPath[indexMin].distance;

                // Минимальное расстояние от startTree
                // до currentVert равно startToCurrent
            }

            // Включение текущей вершины в дерево
            vertexList[currentVert].isInTree = true;
            nTree++;
            adjust_sPath(); // Обновление массива sPath[]
        }
        displayPaths(); // Вывод содержимого sPath[]
        for(int j = 0; j < nVerts; j++) {
            if(sPath[j].distance != INFINITY){
                newMatrix[vertCount][j] = sPath[j].distance;
            }
        }
        vertCount++;
        nTree = 0; // Очистка дерева
        for(int j = 0; j < nVerts; j++)
            vertexList[j].isInTree = false;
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
                if(newMatrix[i][j] == INFINITY){
                    System.out.print("inf ");
                }else{
                    System.out.print(newMatrix[i][j] + "  ");
                }

            }
            System.out.println();
        }
        System.out.println("-------------------------------------------------------------");
    }
    // -------------------------------------------------------------
    public int getMin() // Поиск в sPath элемента
    {                   // с наименьшим расстоянием
        int minDist = INFINITY; // Исходный высокий "минимум"
        int indexMin = -1;

        for(int j = 0; j < nVerts; j++) // Для каждой вершины
        {                               // Если она не включена в дерево
            if(!vertexList[j].isInTree && // и ее расстояние меньше
                    sPath[j].distance < minDist) // старого минимума
            {
                minDist = sPath[j].distance;
                indexMin = j; // Обновление минимума
            }
        }

        return indexMin; // Метод возвращает индекс
    }                    // элемента с наименьшим расстоянием

    // -------------------------------------------------------------
    public void adjust_sPath() {
        // Обновление данных в массиве кратчайших путей sPath
        int column = 0; // Начальная вершина пропускается
        while(column < nVerts) // Перебор столбцов
        {
            // Если вершина column уже включена в дерево, она пропускается
            if(vertexList[column].isInTree) {
                column++;
                continue;
            }
            // Вычисление расстояния для одного элемента sPath
            // Получение ребра от currentVert к column
            int currentToFringe = adjMat[currentVert][column];
            // Суммирование расстояний
            int startToFringe = startToCurrent + currentToFringe;
            // Определение расстояния текущего элемента sPath
            int sPathDist = sPath[column].distance;
            // Сравнение расстояния от начальной вершины с элементом sPath
            if(startToFringe < sPathDist) // Если меньше,
            {                             // данные sPath обновляются
                sPath[column].parentVert = currentVert;
                sPath[column].distance = startToFringe;
            }

            column++;
        }
    }
    // -------------------------------------------------------------
    public void displayPaths()
    {
        for(int j = 0; j < nVerts; j++) // display contents of sPath[]
        {
            System.out.print(vertexList[j].label + "="); // B=

            if(sPath[j].distance == INFINITY)
                System.out.print("inf"); // inf
            else
                System.out.print(sPath[j].distance); // 50

            char parent = vertexList[sPath[j].parentVert].label;
            System.out.print("(" + parent + ") "); // (A)
        }

        System.out.println("");
    }

    // -------------------------------------------------------------
} // Конец класса Graph
////////////////////////////////////////////////////////////////

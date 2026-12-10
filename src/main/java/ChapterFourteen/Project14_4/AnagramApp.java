package ChapterFourteen.Project14_4;



// anagram.java
// Построение списка анаграмм
// Запуск программы: C>java AnagramApp

import java.io.*;

////////////////////////////////////////////////////////////////
class AnagramApp
{
    public static int size;
    static int count;
    static Vertex[] arrChar = new Vertex[100];
    static Graph graph = new Graph();
    private static final int INFINITY = 1000000;
    static int minWeight = INFINITY;
    static String minString = "";
    public static void main(String[] args) throws IOException {
        graph.addVertex('A'); // 0, стартовый город
        graph.addVertex('B'); // 1
        graph.addVertex('C'); // 2
        graph.addVertex('D'); // 3
        graph.addEdge(0, 1, 2); // A–B
        graph.addEdge(1, 2, 3); // B–C
        graph.addEdge(2, 3, 4); // C–D
        graph.addEdge(3, 0, 5); // D–A
        graph.addEdge(0, 2, 9); // A–C
        graph.addEdge(0,1,20);
        graph.addEdge(1,3,10);
        size = graph.getnVerts(); // Определение размера
        count = 0;
        arrChar = graph.getVertexList();
        doAnagram(size,0); // Построение анаграмм
        System.out.println("Minimum: " + minString + " -> " + minWeight);
    }

    //-----------------------------------------------------------
    public static void doAnagram(int newSize, int weight){

        int position = size - newSize;
        if(newSize == 1 || weight >= INFINITY) // Если слово слишком маленькое,
            return; // не продолжать.

        for(int j = 0; j < newSize; j++) {// Для каждой позиции
            if(position > 0){
                doAnagram(newSize - 1, graph.getWeight(arrChar[position - 1], arrChar[position]) + weight); // Построить анаграммы остальных букв
            } else{
                doAnagram(newSize - 1, 0); // Построить анаграммы остальных букв
            }
            if(newSize == 2  && graph.getWeight(arrChar[position], arrChar[position + 1]) != INFINITY){
                // Если внутреннее состояние
                int s = graph.getWeights(arrChar, size);
                if(s < minWeight){
                    minWeight = s;
                    minString = "";
                    for(int h = 0; h < size; h++)
                        minString += arrChar[h].label;
                    minString += arrChar[0].label;
                }
                if(s < INFINITY){
                    displayWord();  // Вывести слово
                    System.out.println(" Weight = " + s);
                }
            }
            rotate(newSize); // Циклический сдвиг всего слова
        }

    }


    //-----------------------------------------------------------
    // rotate left all chars from position to end
    public static void rotate(int newSize) {
        int j;
        int position = size - newSize;
        Vertex temp = arrChar[position]; // Сохранение первой буквы

        for(j = position + 1; j < size; j++) // Сдвиг остальных букв влево
            arrChar[j - 1] = arrChar[j];

        arrChar[j - 1] = temp; // Перемещение первой буквы
    } // на правый край

    //-----------------------------------------------------------
    public static void displayWord() {
        if(count < 99)
            System.out.print(" ");
        if(count < 9)
            System.out.print(" ");
        System.out.print(++count + " ");
        for(int j = 0; j < size; j++)
            System.out.print(arrChar[j].label);
        System.out.flush();
//        if(count % 6 == 0)
//            System.out.println("");
        System.out.print(arrChar[0].label);
    }



    //-------------------------------------------------------------
} // Конец класса AnagramApp
////////////////////////////////////////////////////////////////



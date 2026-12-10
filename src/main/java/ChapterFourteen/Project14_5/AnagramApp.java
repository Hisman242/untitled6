package ChapterFourteen.Project14_5;


// anagram.java
// Построение списка анаграмм
// Запуск программы: C>java AnagramApp

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;

////////////////////////////////////////////////////////////////
class AnagramApp
{
    public static int size;
    static int count;
    static Vertex[] arrChar = new Vertex[100];
    static Graph graph = new Graph();
    private static final int INFINITY = 1000000;
    public static ArrayList<Vertex[]> arrayList  = new  ArrayList<>();
    //    private static boolean visited = false;
    public static void main(String[] args) throws IOException
    {
        graph.addVertex('A'); // 0, стартовый город
        graph.addVertex('B'); // 1
        graph.addVertex('C'); // 2
        graph.addVertex('D'); // 3
        graph.addEdge(0, 1, 20); // A–B
        graph.addEdge(1, 2, 3); // B–C
        graph.addEdge(2, 3, 4); // C–D
        graph.addEdge(3, 0, 5); // D–A
        graph.addEdge(0, 2, 9); // A–C
        graph.addEdge(1, 3, 10);

        size = graph.getnVerts(); // Определение размера
        count = 0;
        arrChar = graph.getVertexList();

        doAnagram(size - 1, 0); // Построение анаграмм
        displayArrayList();

    }
    //-----------------------------------------------------------
    public static void doAnagram(int newSize, int weight) {
        //newSize — длина хвоста, который перебирает текущий вызов. position — индекс, с которого этот хвост начинается.
        int position = size - newSize;
        if(newSize == 1 || weight >= INFINITY) // Если слово слишком маленькое, или пути нет
            return; // не продолжать.
        for(int j = 0; j < newSize; j++) // Для каждой позиции
        {
            if(position > 0 ) { //Если мы начинаем не с первого, берем дорогу от предидущей закрепленной вершиной
                doAnagram(newSize - 1, graph.getWeight(arrChar[position - 1], arrChar[position]) + weight); // Построить анаграммы остальных букв
            } else  { //При начале с 0, выбираем вес 0 и продолжаем
                doAnagram(newSize - 1, 0); // Построить анаграммы остальных букв
            }
            if(newSize == 2 && graph.getWeight(arrChar[position], arrChar[position + 1]) != INFINITY) {//newSize == 2 означает, что мы на уровне последних двух городов.
                // graph.getWeight(arrChar[position], arrChar[position + 1]) != INFINITY проверяет дорогу между последними двумя городами.
                int s = graph.getWeights(arrChar, size);//считает вес всего круга, включая возвращение в A
                if(s < INFINITY ) //проверяет, можно ли сохранить маршрут, если он существует
                {
                    Vertex[] temp = new Vertex[size];//создаёт отдельный массив
                    for (int i = 0; i < size; i++) {//Цикл копирует в него ссылки в текущем порядке.
                        temp[i] = arrChar[i];
                    }
                    arrayList.add(temp);//arrayList.add(temp) сохраняет этот порядок в списке.
                }
            }
            rotate(newSize); // Циклический сдвиг всего слова
        }
    }
    //-----------------------------------------------------------
    // rotate left all chars from position to end
    public static void rotate(int newSize) {
        /*
        Пример работы:
        position = 1, сохраняем B в temp	ABCD
        j = 2, копируем C на позицию 1	ACCD
        j = 3, копируем D на позицию 2	ACDD
        j = 4, цикл закончен.
        Кладём сохранённую B на позицию 3	ACDB
         */
        int j;
        int position = size - newSize;
        Vertex temp = arrChar[position]; // Сохранение первой буквы
        for(j = position + 1; j < size; j++) // Сдвиг остальных букв влево
            arrChar[j - 1] = arrChar[j];

        arrChar[j - 1] = temp; // Перемещение первой буквы на правый край
    }
    //-------------------------------------------------------------
    public static void displayArrayList(){
        boolean repeats = false; //	Пока у текущего маршрута обратный обход не найден.
        int counter = 1;//	Начинаем читать первый маршрут с позиции после A(1 вершины)
        for (int i = 0; i < arrayList.size(); i++) {//	По очереди выбираем каждый сохранённый маршрут.
            Vertex[] vertex = arrayList.get(i);//	Берём текущий маршрут, для которого решаем, печатать ли его.
            for (int j = i+1; j < arrayList.size(); j++) {//Ищем обратный обход среди записей, которые стоят дальше.
                Vertex[] compare = arrayList.get(j);//Берём второй маршрут для сравнения с vertex.
                boolean flag = true;//	Для этой пары пока предполагаем, что все позиции совпадут в обратном порядке.
                for (int k = size - 1; k >= 1 ; k--) {//k идёт по compare справа налево. counter идёт по vertex слева направо.
                    /*
                    При четырёх городах сравниваются такие позиции:
                    vertex[1]	compare[3]
                    vertex[2]	compare[2]
                    vertex[3]	compare[1]
                    counter++ сначала берёт вершину по текущему индексу, затем повышает индекс на единицу. Стартовую A на позиции 0 пропускают оба указателя.

                    При первом различии flag становится false. Даже если дальше несколько вершин совпадут, флаг останется false до конца этой пары.
                    Если все позиции совпали, flag останется true, и только тогда repeats станет true. counter = 1 готовит индекс для сравнения со следующим маршрутом.

                    Разница между флагами видна по тому, когда они создаются. flag создаётся заново для каждого j и отвечает за одну пару.
                    repeats хранит ответ для всего маршрута i: встретился ли хотя бы один обратный обход среди следующих записей.
                    Если такой обход уже встретился, последующие несовпадения не сотрут результат.
                     */
                    if(compare[k] != vertex[counter++]){
                        flag = false; //При первом различии flag становится false.
                    }
                } if(flag){
                    repeats = true; //Когда flag == false, этот блок просто пропускается. Никто не записывает в repeats новое значение, поэтому там остаётся старое true.
                }
                counter = 1;
            }
            if(!repeats){
                System.out.print(++count + " ");
                for (int k = 0; k < size; k++) {
                    System.out.print(vertex[k].label);
                }
                System.out.print("A");
                System.out.println();
            }
            repeats = false;
        }
    }
    //-------------------------------------------------------------
} // Конец класса AnagramApp
////////////////////////////////////////////////////////////////
package multi;
/*
Написать программу, складывающую в двух параллельных потоках суммы чисел:
в 1 потоке - от 1 до 500 включительно;
во 2 потоке - от 501 до 1000 включительно
(дополнительно: увеличить количество массивов для суммирования)
(дополнительно: сделать общий счетчик операций)
(дополнительно: сделать механизм приостановки работы потоков по условию)
(дополнительно: сделать механизм одновременного запуска потоков.)

Вывести результат в стандартный поток в формате {имя потока}: {Результат вычислений}
Затем просуммировать результат вычислений в потоке main и вывести в том же формате.
*/
public class Multi {

    private static final Object lock = new Object();
    private static int operationCount = 0;

    public static void main(String[] args) throws InterruptedException {
        int threadCount = 10;
        int totalNumbers = 100_000;
        int chunkSize = totalNumbers / threadCount;
        int result = 0;
        int[] results = new  int[threadCount];
        Thread[] threads = new Thread[threadCount];
        for (int i = 0; i < threadCount; i++) {
            int start = i * chunkSize + 1;
            int end = start + chunkSize - 1;
            int index = i;
            threads[i] = new Thread(() -> {
                results[index] = count(start, end);
            });
        }

        for (Thread thread : threads) {
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        for (int j : results) {
            result += j;
        }
        System.out.println(result);
        System.out.println("operationCount: " + operationCount);


    }

    private static int count(int start, int end) {
        int sum = 0;
        for (int i = start; i <= end ; i++) {
            sum += i;
            synchronized (lock) {
                operationCount++;
            }
        }
        System.out.println(Thread.currentThread().getName() + " : " + sum);
        return sum;
    }

}

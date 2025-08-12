package ru.netology.stats;

public class StatsService {

    public long totalSumSales(long[] sales) {
        long sum = 0;

        for (long sale : sales) {
            sum = sum + sale;
        }
        return sum;
    }

    public long averageSumSales(long[] sales) {

        long s = totalSumSales(sales);

        long averageSum = s / sales.length;

        return averageSum;
    }

    public int minSales(long[] sales) {
        int minMonth = 0; // номер месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) { // значит, в рассматриваемом i-м месяце продаж меньше
                minMonth = i; // запомним его как минимальный
            }
        }

        return minMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int maxSales(long[] sales) {
        int maxMonth = 0; // номер месяца с максимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) { // значит, в рассматриваемом i-м месяце продаж больше
                maxMonth = i; // запомним его как максимальный
            }
        }

        return maxMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int amountBelowAverage(long[] sales) {
        int i = 0;
        long l = averageSumSales(sales);

        for (long sale : sales) {
            if (sale < l) {
                i++;
            }
        }
        return i;
    }

    public int amountAboveAverage(long[] sales) {
        int i = 0;
        long l = averageSumSales(sales);

        for (long sale : sales) {
            if (sale > l) {
                i++;
            }
        }
        return i;
    }

}

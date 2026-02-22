package com.example.fileFilterUtil.output;

import com.example.fileFilterUtil.lineClassifier.LineType;
import com.example.fileFilterUtil.models.Statistics;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

/**
 * Класс для сбора статистики на сонове строк разного типа
 */
@Component
public class StatisticsCollector {
    private long integerCount = 0L;
    private long floatCount = 0L;
    private long stringCount = 0L;

    private BigInteger maxInt = BigInteger.ZERO;
    private BigInteger minInt = BigInteger.ZERO;
    private BigInteger sumInt = BigInteger.ZERO;

    private BigDecimal maxFloat = BigDecimal.ZERO;
    private BigDecimal minFloat = BigDecimal.ZERO;
    private BigDecimal sumFloat = BigDecimal.ZERO;

    private long maxStringLength = Long.MIN_VALUE;
    private long minStringLength = Long.MAX_VALUE;

    /**
     * Метод делает инкремент к статистике на основе строки и ее типа
     *
     * @param lineType тип строки в виде enum {@link LineType}
     * @param line     строка, на основе которой происходит инкремент
     */
    public void increment(LineType lineType, String line) {
        switch (lineType) {
            case INTEGER -> collectIntegerStatistics(line);
            case FLOAT -> collectFloatStatistics(line);
            case STRING -> collectStringStatistics(line);
        }
    }

    /**
     * Метод формирующий модель {@link Statistics} со всей собранной статистикой
     *
     * @return модель {@link Statistics} со всей собранной статистикой
     */
    public Statistics getStatistics() {
        return new Statistics(
                integerCount,
                floatCount,
                stringCount,
                maxInt,
                minInt,
                sumInt,
                getAverageInt(),
                maxFloat,
                minFloat,
                sumFloat,
                getAverageFloat(),
                minStringLength,
                maxStringLength
        );
    }

    /**
     * Метод для подсчета среднего арифметического значения целых чисел
     *
     * @return среднее арифметического значение целых чисел в виде типа {@code BigDecimal}
     */
    private BigDecimal getAverageInt() {
        return integerCount > 0
                ? new BigDecimal(sumInt).divide(BigDecimal.valueOf(integerCount), 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;
    }

    /**
     * Метод для подсчета среднего арифметического значения вещественных чисел
     *
     * @return среднее арифметического значение вещественных чисел в виде типа {@code BigDecimal}
     */
    private BigDecimal getAverageFloat() {
        return floatCount > 0
                ? sumFloat.divide(BigDecimal.valueOf(floatCount), 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;
    }

    /**
     * Метод собирает статистику для всех целых чисел
     * @param line строка, на сонове которой собирается статистика
     */
    private void collectIntegerStatistics(String line) {
        BigInteger currentIntNumber = new BigInteger(line);

        integerCount++;
        maxInt = (maxInt.equals(BigInteger.ZERO) || currentIntNumber.compareTo(maxInt) > 0) ? currentIntNumber : maxInt;
        minInt = (minInt.equals(BigInteger.ZERO) || currentIntNumber.compareTo(minInt) < 0) ? currentIntNumber : minInt;
        sumInt = sumInt.add(currentIntNumber);
    }

    /**
     * Метод собирает статистику для всех вещественных чисел
     * @param line строка, на сонове которой собирается статистика
     */
    private void collectFloatStatistics(String line) {
        BigDecimal currentFloatNumber = new BigDecimal(line);

        floatCount++;
        maxFloat = (maxFloat.equals(BigDecimal.ZERO) || currentFloatNumber.compareTo(maxFloat) > 0) ?
                currentFloatNumber : maxFloat;
        minFloat = (minFloat.equals(BigDecimal.ZERO) || currentFloatNumber.compareTo(minFloat) < 0) ?
                currentFloatNumber : minFloat;
        sumFloat = sumFloat.add(currentFloatNumber);
    }

    /**
     * Метод собирает статистику для всех строк
     * @param line строка, на сонове которой собирается статистика
     */
    private void collectStringStatistics(String line) {
        stringCount++;
        maxStringLength = Math.max(maxStringLength, line.length());
        minStringLength = Math.min(minStringLength, line.length());
    }
}

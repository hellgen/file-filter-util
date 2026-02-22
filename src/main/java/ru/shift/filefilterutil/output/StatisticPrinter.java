package com.example.fileFilterUtil.output;

import com.example.fileFilterUtil.models.Arguments;
import com.example.fileFilterUtil.models.Statistics;
import org.springframework.stereotype.Component;

import static com.example.fileFilterUtil.util.Constants.*;

/**
 * Класс для вывода статистики
 */
@Component
public class StatisticPrinter {

    /**
     * Метод выводит полную или краткую статистику, в зависимости от входных параметров
     *
     * @param statistics модель {@link Statistics}, которая хранит в себе всю собранную статистику по входным файлам
     * @param arguments  модель {@link Arguments}, которая хранит в себе все переданные на вход программе параметры
     */
    public void print(Statistics statistics, Arguments arguments) {
        if (arguments.isFullStats()) {
            System.out.println(getFullStatistics(statistics));
        } else {
            System.out.println(getShortStatistics(statistics));
        }
    }

    /**
     * Метод формирует строку с краткой статистикой
     *
     * @param statistics модель {@link Statistics}, которая хранит в себе всю собранную статистику по входным файлам
     * @return строка с краткой статистикой
     */
    private String getShortStatistics(Statistics statistics) {
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append(SHORT_STATISTICS);

        if (statistics.integerCount() > 0) {
            stringBuilder.append(System.lineSeparator())
                    .append(String.format(
                            INT_SHORT_STATISTICS,
                            statistics.integerCount()
                    ));
        }

        if (statistics.floatCount() > 0) {
            stringBuilder.append(System.lineSeparator())
                    .append(String.format(
                            FLOAT_SHORT_STATISTICS,
                            statistics.floatCount()
                    ));
        }

        if (statistics.integerCount() > 0) {
            stringBuilder.append(System.lineSeparator())
                    .append(String.format(
                            STRING_SHORT_STATISTICS,
                            statistics.stringCount()
                    ));
        }

        return stringBuilder.toString();
    }

    /**
     * Метод формирует строку с полной статистикой
     *
     * @param statistics модель {@link Statistics}, которая хранит в себе всю собранную статистику по входным файлам
     * @return строка с полной статистикой
     */
    private String getFullStatistics(Statistics statistics) {
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append(FULL_STATISTICS);

        if (statistics.integerCount() > 0) {
            stringBuilder.append(System.lineSeparator())
                    .append(String.format(
                            INT_FULL_STATISTICS,
                            statistics.integerCount(),
                            statistics.maxInt(),
                            statistics.minInt(),
                            statistics.sumInt(),
                            statistics.avgInt()
                    ));
        }

        if (statistics.floatCount() > 0) {
            stringBuilder.append(System.lineSeparator())
                    .append(String.format(
                            FLOAT_FULL_STATISTICS,
                            statistics.floatCount(),
                            statistics.maxFloat(),
                            statistics.minFloat(),
                            statistics.sumFloat(),
                            statistics.avgFloat()
                    ));
        }

        if (statistics.integerCount() > 0) {
            stringBuilder.append(System.lineSeparator())
                    .append(String.format(
                            STRING_FULL_STATISTICS,
                            statistics.stringCount(),
                            statistics.maxStringLength(),
                            statistics.minStringLength()
                    ));
        }

        return stringBuilder.toString();
    }
}

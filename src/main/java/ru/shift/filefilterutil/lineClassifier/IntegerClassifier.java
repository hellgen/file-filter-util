package com.example.fileFilterUtil.lineClassifier;

import org.springframework.stereotype.Component;

/**
 * Реализация интерфейса {@link LineClassifier} для определения строк как целых чисел
 */
@Component
public class IntegerClassifier implements LineClassifier {

    /**
     * Метод для определения, является ли строка целым числом
     * @param line строка, которая проверяется на соответствие целому числу
     * @return {@code true}, если строка соответствует целому числу, иначе {@code false}
     */
    public boolean supports(String line) {
        return line.matches("-?\\d+");
    }

    /**
     * Метод для определения строки как целого числа
     * @return Тип классифицированной строки в виде enum {@link LineType} со значением {@code INTEGER}
     */
    public LineType classify() {
        return LineType.INTEGER;
    }
}

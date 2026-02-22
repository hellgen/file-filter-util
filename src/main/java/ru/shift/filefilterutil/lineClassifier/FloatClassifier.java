package com.example.fileFilterUtil.lineClassifier;

import org.springframework.stereotype.Component;

/**
 * Реализация интерфейса {@link LineClassifier} для определения строк как вещественных чисел
 */
@Component
public class FloatClassifier implements LineClassifier {

    /**
     * Метод для определения, является ли строка вещественным числом
     *
     * @param line строка, которая проверяется на соответствие вещественному числу
     * @return {@code true}, если строка соответствует вещественному числу, иначе {@code false}
     */
    public boolean supports(String line) {
        return line.matches("-?\\d+\\.\\d+(?:[eE][+-]?\\d+)?");
    }

    /**
     * Метод для определения строки как вещественного числа
     *
     * @return Тип классифицированной строки в виде enum {@link LineType} со значением {@code FLOAT}
     */
    public LineType classify() {
        return LineType.FLOAT;
    }
}
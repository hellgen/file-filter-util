package com.example.fileFilterUtil.lineClassifier;

import org.springframework.stereotype.Component;

/**
 * Реализация интерфейса {@link LineClassifier} для определения строк как тип {@code String}
 */
@Component
public class StringClassifier implements LineClassifier {

    /**
     * Метод для определения, является ли строка типом {@code String}, и нельзя ли ее привести к целому
     * или вещественному числу
     *
     * @param line строка, которая проверяется на соответствие типу {@code String} (не соответствует целым
     *             и вещественным числам
     * @return {@code true}, если строка соответствует типу данных {@code String}, иначе {@code false}
     */
    public boolean supports(String line) {
        return !line.matches("-?\\d+(\\.\\d+)?");
    }

    /**
     * Метод для определения строки как тип {@code String}
     *
     * @return Тип классифицированной строки в виде enum {@link LineType} со значением {@code STRING}
     */
    public LineType classify() {
        return LineType.STRING;
    }
}
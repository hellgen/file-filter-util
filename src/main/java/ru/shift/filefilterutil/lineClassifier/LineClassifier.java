package com.example.fileFilterUtil.lineClassifier;

/**
 * Интерфейс для определения типа данных строки (можно ли привести строку к типу данных)
 */
public interface LineClassifier {

    /**
     * Метод для определения, является ли строка одним из типов данных, указанных в реализации метода.
     *
     * @param line строка, которая проверяется на соответствие конкретному типу данных
     * @return {@code true}, если строка соответствует конкретному типу данных, иначе {@code false}
     */
    boolean supports(String line);

    /**
     * Метод для определения строки как одного из типов enum {@link LineType}
     *
     * @return Тип классифицированной строки в виде enum {@link LineType}
     */
    LineType classify();
}

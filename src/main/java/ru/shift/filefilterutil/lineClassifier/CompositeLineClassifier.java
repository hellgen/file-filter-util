package com.example.fileFilterUtil.lineClassifier;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Класс для классификации любой строки по типам: целые числа, вещественныеу и строки
 */
@Component
@RequiredArgsConstructor
public class CompositeLineClassifier {

    private final List<LineClassifier> classifiers;

    /**
     * Метод классифицирует строки по типам данных: целые числа, вещественныеу и строки
     *
     * @param line строка, тип которой нужно узнать
     * @return Тип классифицированной строки в виде enum {@link LineType}
     */
    public LineType classify(String line) {
        return classifiers.stream()
                .filter(c -> c.supports(line))
                .findFirst()
                .map(LineClassifier::classify)
                .orElse(LineType.STRING);
    }
}


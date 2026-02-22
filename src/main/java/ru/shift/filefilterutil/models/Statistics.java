package com.example.fileFilterUtil.models;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * Модель для отображения и использования собранной статистики по входным файлам
 *
 * @param integerCount    количество целых чисел
 * @param floatCount      количество вещественных чисел
 * @param stringCount     количесство строк
 * @param maxInt          максимальное значение целых чисел
 * @param minInt          минимальное значение целых чисел
 * @param sumInt          сумма целых чисел
 * @param avgInt          среднее арифметическое значение целых чисел
 * @param maxFloat        максимальное значение вещественных чисел
 * @param minFloat        минимальное значение вещественных чисел
 * @param sumFloat        сумма чисел вещественных чисел
 * @param avgFloat        среднее арифметическое значение вещественных чисел
 * @param minStringLength минимальная длина строки
 * @param maxStringLength максимальная длина строки
 */
public record Statistics(
        long integerCount,
        long floatCount,
        long stringCount,

        BigInteger maxInt,
        BigInteger minInt,
        BigInteger sumInt,
        BigDecimal avgInt,

        BigDecimal maxFloat,
        BigDecimal minFloat,
        BigDecimal sumFloat,
        BigDecimal avgFloat,

        long minStringLength,
        long maxStringLength
) {
}
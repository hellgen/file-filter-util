package com.example.fileFilterUtil.util;

/**
 * Класс для хранения констант программы
 */
public class Constants {

    public static final String INTEGER_TXT = "integer.txt";

    public static final String FLOAT_TXT = "float.txt";

    public static final String STRING_TXT = "string.txt";

    public static final String SHORT_STATISTICS = "Краткая статистика:";

    public static final String INT_SHORT_STATISTICS = """
            Целые числа:
            Количество: %s
            """;

    public static final String FLOAT_SHORT_STATISTICS = """
            Вещественные числа:
            Количество: %s
            """;

    public static final String STRING_SHORT_STATISTICS = """
            Строки:
            Количество: %s
            """;

    public static final String FULL_STATISTICS = "Полная статистика:";

    public static final String INT_FULL_STATISTICS = """
            Целые числа:
            Количество: %s
            Максимальное значение: %s
            Минимальное значение: %s
            Сумма: %s
            Среднее значение: %s
            """;

    public static final String FLOAT_FULL_STATISTICS = """
            Вещественные числа:
            Количество: %s
            Максимальное значение: %s
            Минимальное значение: %s
            Сумма: %s
            Среднее значение: %s
            """;

    public static final String STRING_FULL_STATISTICS = """
            Строки:
            Количество: %s
            Максимальная длина: %s
            Минимальная длина: %s
            """;

    public static final String WORK_WITH_FILE_EXCEPTION_MESSAGE = "Ошибка при работе с файлами";

    public static final String WRITE_LINE_IN_FILE_EXCEPTION_MESSAGE = "Ошибка при записи строки в файл";

    public static final String OPEN_FILE_EXCEPTION_MESSAGE = "Ошибка при открытии файла";

    public static final String CANT_CREATE_FILE_EXCEPTION = "Невозможно создать файл {}";
}

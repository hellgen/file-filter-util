package com.example.fileFilterUtil.models;

import java.util.List;

import lombok.Data;

import java.util.ArrayList;

/**
 * Модель для представления и использования входных параметров программы
 */
@Data
public class Arguments {
    private List<String> inputFiles = new ArrayList<>();        // список входных файлов
    private String outputPath = System.getProperty("user.dir"); // по умолчанию корневая директори проекта
    private String prefix = "";                                 // префикс выходных файлов
    private boolean addToExisting = false;                      // флаг для добавления файлов в конце файла
    private boolean fullStats = false;                          // флаг для вывода полной статистики

    /**
     * Метод добавляет указанный файл в список входных файлов
     *
     * @param file путь до входного файла
     */
    public void addInputFile(String file) {
        inputFiles.add(file);
    }
}

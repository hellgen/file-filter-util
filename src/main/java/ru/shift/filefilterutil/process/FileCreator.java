package com.example.fileFilterUtil.process;

import com.example.fileFilterUtil.models.Arguments;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;

import static com.example.fileFilterUtil.util.Constants.CANT_CREATE_FILE_EXCEPTION;

/**
 * Класс для создания выходных файлов и директорий, в которых они должны находиться.
 */
@Slf4j
@Component
public class FileCreator {

    /**
     * Метод для создания выходных файлов
     *
     * @param arguments модель {@link Arguments} для представления и использования входных параметров программы
     * @param fileName  строка с названием выходного файла
     */
    public void createFile(Arguments arguments, String fileName) {
        createDirectory(arguments.getOutputPath());

        File file = new File(arguments.getOutputPath(), arguments.getPrefix() + fileName);

        try {
            file.createNewFile();
        } catch (IOException e) {
            log.error(CANT_CREATE_FILE_EXCEPTION, arguments.getPrefix() + fileName);
        }
    }

    /**
     * Метод создает директорию для выходных файлов, если ее не существует
     *
     * @param outputDirectory выходная директория в виде строки
     */
    private void createDirectory(String outputDirectory) {
        File file = new File(outputDirectory);

        if (!file.exists()) {
            file.mkdirs();
        }
    }
}


package com.example.fileFilterUtil.process;

import com.example.fileFilterUtil.lineClassifier.CompositeLineClassifier;
import com.example.fileFilterUtil.lineClassifier.LineType;
import com.example.fileFilterUtil.models.Arguments;
import com.example.fileFilterUtil.models.Statistics;
import com.example.fileFilterUtil.output.StatisticsCollector;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.stream.Stream;

import static com.example.fileFilterUtil.util.Constants.*;

/**
 * Класс для обработки входных файлов
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FileProcessor {

    private final CompositeLineClassifier compositeLineClassifier;
    private final StatisticsCollector statisticsCollector;
    private final FileCreator fileCreator;

    /**
     * Метод обрабатывает все входные файлы и собирает статистику по всем строчкам всех входных файлов,
     * а затем выводит ее
     *
     * @param arguments модель {@link Arguments} для представления и использования входных параметров программы
     * @return модель {@link Statistics} со всей собранной статистикой
     */
    public Statistics process(Arguments arguments) {
        try (CustomFileWriter intWriter = new CustomFileWriter(fileCreator, arguments, INTEGER_TXT);
             CustomFileWriter floatWriter = new CustomFileWriter(fileCreator, arguments, FLOAT_TXT);
             CustomFileWriter stringWriter = new CustomFileWriter(fileCreator, arguments, STRING_TXT)) {

            Map<LineType, CustomFileWriter> writersMap = Map.of(
                    LineType.INTEGER, intWriter,
                    LineType.FLOAT, floatWriter,
                    LineType.STRING, stringWriter
            );

            handleFiles(arguments, writersMap);

        } catch (IOException e) {
            log.error(WORK_WITH_FILE_EXCEPTION_MESSAGE, e);
        }

        return statisticsCollector.getStatistics();
    }

    /**
     * Метод для обработки входящих файлов и сбора статистики по ним
     *
     * @param arguments  модель {@link Arguments} для представления и использования входных параметров программы
     * @param writersMap мапа с типами строк в ключе и {@link CustomFileWriter} типа строк в значении
     */
    private void handleFiles(Arguments arguments, Map<LineType, CustomFileWriter> writersMap) {
        for (String filePath : arguments.getInputFiles()) {
            try (Stream<String> lines = Files.lines(Path.of(filePath))) {
                lines.forEach(line -> {
                    try {
                        LineType lineType = compositeLineClassifier.classify(line);
                        writersMap.get(lineType).write(line);
                        statisticsCollector.increment(lineType, line);
                    } catch (IOException e) {
                        log.error(WRITE_LINE_IN_FILE_EXCEPTION_MESSAGE, e);
                    }
                });
            } catch (IOException e) {
                log.error(OPEN_FILE_EXCEPTION_MESSAGE, e);
            }
        }
    }
}


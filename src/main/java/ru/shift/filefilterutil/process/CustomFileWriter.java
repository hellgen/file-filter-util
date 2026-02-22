package com.example.fileFilterUtil.process;

import com.example.fileFilterUtil.models.Arguments;
import lombok.RequiredArgsConstructor;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * Класс позволяет использовать функционал {@link BufferedWriter}, объявляя {@link CustomFileWriter}
 * в try-with-resources, и создавая файлы, в которых может идти запись только по необходимости
 */
@RequiredArgsConstructor
public class CustomFileWriter extends Writer {

    private final FileCreator fileCreator;
    private final Arguments arguments;
    private final String outputFileName;
    private BufferedWriter bufferedWriter;

    @Override
    public void write(char[] cbuf, int off, int len) throws IOException {
        init();
        bufferedWriter.write(cbuf, off, len);
        bufferedWriter.newLine();
    }

    @Override
    public void flush() throws IOException {
        if (bufferedWriter != null) {
            bufferedWriter.flush();
        }
    }

    @Override
    public void close() throws IOException {
        if (bufferedWriter != null) {
            bufferedWriter.close();
        }
    }

    /**
     * Метод инициализирует {@link BufferedWriter}, если это еще не было сделано, и создает выходной файл
     * в указанной директории
     *
     * @throws IOException если файл существует, но является каталогом, а не обычным файлом, не существует,
     * но не может быть создан, или не может быть открыт по какой-либо другой причине
     */
    private void init() throws IOException {
        if (bufferedWriter == null) {
            fileCreator.createFile(arguments, outputFileName);
            bufferedWriter = new BufferedWriter(
                    new FileWriter(
                            new File(arguments.getOutputPath(), arguments.getPrefix() + outputFileName),
                            StandardCharsets.UTF_8,
                            arguments.isAddToExisting()
                    )
            );
        }
    }
}

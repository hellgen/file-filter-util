package com.example.fileFilterUtil.input;

import com.example.fileFilterUtil.models.Arguments;
import org.springframework.stereotype.Component;

/**
 * Класс {@link ArgumentParser} парсит аргументы программы в модель {@link Arguments}
 */
@Component
public class ArgumentParser {

    /**
     * Метод преобразует {@code String...} с аргументами в модель {@link Arguments}
     *
     * @param args переменное количество входных параметров программы
     * @return Модель {@link Arguments} с входными параметрами программы
     */
    public Arguments parse(String... args) {
        Arguments arguments = new Arguments();

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-f", "--full" -> arguments.setFullStats(true);
                case "-s", "--short" -> arguments.setFullStats(false);
                case "-o", "--output" -> {
                    if (i + 1 < args.length) {

                        String outputDirectory = args[++i];

                        if (outputDirectory.startsWith("/")) {
                            arguments.setOutputPath(System.getProperty("user.dir") + outputDirectory);
                        } else {
                            arguments.setOutputPath(outputDirectory);
                        }
                    }
                }
                case "-p", "--prefix" -> {
                    if (i + 1 < args.length) {
                        arguments.setPrefix(args[++i]);
                    }
                }
                case "-a", "--add" -> arguments.setAddToExisting(true);
                default -> arguments.addInputFile(args[i]);
            }
        }
        return arguments;
    }
}

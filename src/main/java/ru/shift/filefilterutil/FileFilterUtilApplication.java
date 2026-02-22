package com.example.fileFilterUtil;

import com.example.fileFilterUtil.input.ArgumentParser;
import com.example.fileFilterUtil.models.Arguments;
import com.example.fileFilterUtil.models.Statistics;
import com.example.fileFilterUtil.output.StatisticPrinter;
import com.example.fileFilterUtil.process.FileProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Основной класс, который запускает Spring Boot приложение
 */
@SpringBootApplication
@RequiredArgsConstructor
public class FileFilterUtilApplication implements CommandLineRunner {

    private final ArgumentParser argumentParser;
    private final FileProcessor fileProcessor;
    private final StatisticPrinter statisticPrinter;

    /**
     * Основной метод, запускающий программу
     *
     * @param args массив типа {@code String[]} с входными параметрами программы
     */
    public static void main(String[] args) {
        SpringApplication.run(FileFilterUtilApplication.class, args);
    }

    /**
     * Метод запускает выполнение основной логики программы
     *
     * @param args переменное количество аргументов с входными параметрами программы
     */
    @Override
    public void run(String... args) {
        Arguments arguments = argumentParser.parse(args);
        Statistics statistics = fileProcessor.process(arguments);
        statisticPrinter.print(statistics, arguments);
    }
}

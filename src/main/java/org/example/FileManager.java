package org.example;

import java.io.*;
import java.util.ArrayList;

public class FileManager {
    private BufferedWriter writerInt = null;
    private BufferedWriter writerFloat = null;
    private BufferedWriter writerString = null;

    private String outputDirectoryPath = ".";
    private String prefixFileName = "";
    private FileWriteStatus fileWriteStatus = FileWriteStatus.REWRITE;

    private int сountErrorEntry = 0;

    public FileManager(ConfigurationUtil config) {
        outputDirectoryPath = config.getOutputDirectoryPath();
        prefixFileName = config.getPrefixFileName();
        fileWriteStatus = config.getFileWriteStatus();

        File directory = new File(outputDirectoryPath);
        if (!directory.exists()) {
            System.out.println("Внимание! Указанной директории не существует. Выходные файлы будут перенаправлены в текущую папку.");
            outputDirectoryPath = ".";
        }
    }

    public ArrayList<String> readFileData(String fileName) {
        ArrayList<String> fileData = new ArrayList<String>();

        try (BufferedReader br= new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null)
                fileData.add(line);
        } catch (IOException e) {
            System.out.println("Ошибка! Не удалось прочитать файл " + fileName);
        }
        return fileData;
    }

    public void writeFileData(String element, StateLine state) {
        switch (state) {
            case StateLine.INT -> writerInt = write(element, writerInt, ConfigurationUtil.FILE_NAME_INT);
            case StateLine.FLOAT -> writerFloat = write(element, writerFloat, ConfigurationUtil.FILE_NAME_FLOAT);
            case StateLine.STRING -> writerString = write(element, writerString, ConfigurationUtil.FILE_NAME_STRING);
        }
    }

    private BufferedWriter write(String element, BufferedWriter bw, String fileName) {
        try {
            File file = new File(outputDirectoryPath, prefixFileName + fileName);

            if (bw == null)
                bw = new BufferedWriter(new FileWriter(file, fileWriteStatus == FileWriteStatus.APPEND));

            bw.write(element + System.lineSeparator());

            bw.flush();
        }
        catch (IOException e) {
            сountErrorEntry++;
        }
        return bw;
    }

    public void printCountErrorEntry() {
        if (сountErrorEntry > 0)
            System.out.println("Внимание! Количество незаписанных в файлы элементов из-за ошибок составило: " + сountErrorEntry);
    }

    public void close() {
        closeBuffer(writerInt);
        closeBuffer(writerFloat);
        closeBuffer(writerString);
    }

    private void closeBuffer(BufferedWriter bw) {
        if (bw != null) {
            try {
                bw.close();
            } catch (IOException e) {
                System.out.println("Ошибка! Не удалось закрыть поток.");
            }
        }
    }
}

package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ConfigurationUtil config = new ConfigurationUtil();
        config.setOption(args);

        FileManager fileManager = new FileManager(config);
        StatisticsManager statisticsManager = new StatisticsManager(config);

        ArrayList<String> listInputFileNames = config.getListInputFileNames();

        Identifier identifier = new Identifier();

        for (int fileIndex = 0; fileIndex < listInputFileNames.size(); fileIndex++) {
            ArrayList<String> fileData = fileManager.readFileData(listInputFileNames.get(fileIndex));

            for (int stringIndex = 0; stringIndex < fileData.size(); stringIndex++) {
                String line = fileData.get(stringIndex);

                StateLine lineState = identifier.identifyState(line);

                statisticsManager.addElement(line, lineState);

                fileManager.writeFileData(line, lineState);
            }
        }

        statisticsManager.printStatistics();
        fileManager.printCountErrorEntry();
        fileManager.close();
    }
}
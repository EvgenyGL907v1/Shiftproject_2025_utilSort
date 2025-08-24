package org.example;

import java.util.ArrayList;

public class ConfigurationUtil {
    public static final String FILE_NAME_INT = "integers.txt";
    public static final String FILE_NAME_FLOAT = "floats.txt";
    public static final String FILE_NAME_STRING = "strings.txt";

    private String outputDirectoryPath = ".";
    private String prefixFileName = "";
    private FileWriteStatus fileWriteStatus = FileWriteStatus.REWRITE;

    private ArrayList<String> listInputFileNames = new ArrayList<String>();

    private boolean enableShortStatistics = false;
    private boolean enableFullStatistics = false;

    public void setOption(String[] input) {
        for (int i = 0; i < input.length; i++) {
            switch (input[i]) {
                case "-o": // Опция -o задает путь для выходных файлов.
                    if (i + 1 >= input.length || input[i+1].startsWith("-")) {
                        System.out.println("Предупреждение: После опции \"" + input[i] + "\" должен следовать путь для результатов! Опция \"" + input[i] + "\" не будет учтена.");
                        break;
                    }
                    String path = "";
                    while (i + 1 < input.length && !input[i+1].startsWith("-")) {
                        path += input[i+1] + " ";
                        i++;
                    }
                    outputDirectoryPath = path.substring(0, path.length()-1);
                    break;

                case "-p": // Опция -p задает префикс названия выходных файлов.
                    if (i + 1 >= input.length) {
                        System.out.println("Предупреждение: После опции \"" + input[i] + "\" должен следовать префикс имени выходных файлов! Опция \"" + input[i] + "\" не будет учтена.");
                        break;
                    }

                    if (input[i+1].matches("^[^/:*?\"<>\\\\|]+$")) {
                        prefixFileName = input[i + 1];
                    } else {
                        prefixFileName = "";
                        System.out.println("Предупреждение: В заданном прификсе названия выходных файлов присутствует недопустимый символ! Префикс имени не будет учтен. Список недопустимых символов: \\/:*?\"><|");
                    }
                    i++;
                    break;

                case "-a": // Опция -a задает статус записи в файл (добавление в конец/ перезапись).
                    fileWriteStatus = FileWriteStatus.APPEND;
                    break;

                case "-s": // Опция -s включает вывод краткой статистики в консоль.
                    enableShortStatistics = true;
                    break;

                case "-f": // Опция -f включает вывод полной статистики в консоль.
                    enableFullStatistics = true;
                    break;

                default:
                    if (input[i].matches("^.+\\.txt$")) {
                        listInputFileNames.add(input[i]);
                        break;
                    }

                    System.out.println("Предупреждение: Неизвестная опция \"" + input[i] +"\"" + " Опция \"" + input[i] + "\" не будет учтена.");
                    break;
            }
        }
    }

    public String getOutputDirectoryPath() {
        return outputDirectoryPath;
    }

    public String getPrefixFileName() {
        return prefixFileName;
    }

    public FileWriteStatus getFileWriteStatus() {
        return fileWriteStatus;
    }

    public ArrayList<String> getListInputFileNames() {
        return listInputFileNames;
    }
    public boolean getEnableShortStatistics() {
        return enableShortStatistics;
    }

    public boolean getEnableFullStatistics() {
        return enableFullStatistics;
    }
}

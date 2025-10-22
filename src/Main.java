import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Main{

    public static void createTestGallery(String basePath) {
        File testDir = new File(basePath, "TestGallery");
        if (testDir.exists()) {
            deleteDirectory(testDir);
        }
        testDir.mkdirs();

        System.out.println("Создание тестовой галереи в: " + testDir.getAbsolutePath());

        createTestFiles(testDir);

        System.out.println("Тестовая галерея создана!");
        System.out.println("Можно запускать GalleryOptimizerGUI и выбирать папку: " + testDir.getAbsolutePath());
    }

    private static void createTestFiles(File baseDir) {
        try {
            String[] testFiles = {
                    "IMG_20230115_120000.jpg",
                    "IMG_20230115_120000_copy.jpg",  // Дубликат
                    "photo_2023-02-20 15.30.00.png",
                    "2023-03-10 vacation.jpg",
                    "15042023_selfie.png",
                    "IMG_20230401_180000.jpg",
                    "IMG_20230401_180000_duplicate.jpg",  // Дубликат
                    "2023-05-05 09.15.30.jpg"
            };

            File subDir1 = new File(baseDir, "SubFolder1");
            File subDir2 = new File(baseDir, "SubFolder2");
            subDir1.mkdir();
            subDir2.mkdir();

            for (int i = 0; i < testFiles.length; i++) {
                String filename = testFiles[i];
                File targetFile;

                if (i % 3 == 0) {
                    targetFile = new File(subDir1, filename);
                } else if (i % 3 == 1) {
                    targetFile = new File(subDir2, filename);
                } else {
                    targetFile = new File(baseDir, filename);
                }

                createMockImageFile(targetFile);

                setFileDate(targetFile, filename);
            }

            createTestReport(baseDir);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void createMockImageFile(File file) throws IOException {
        try (FileWriter writer = new FileWriter(file)) {
            writer.write("Mock image data for: " + file.getName() + "\n");
            writer.write("This is a test file created by TestGalleryCreator\n");
            writer.write("File size: " + (1000 + (int)(Math.random() * 5000)) + " bytes\n");
        }
    }

    private static void setFileDate(File file, String filename) {
        try {
            Date fileDate = parseDateFromFilename(filename);
            if (!file.setLastModified(fileDate.getTime())) {
                System.out.println("Не удалось установить дату для: " + filename);
            }
        } catch (Exception e) {
            System.out.println("Ошибка установки даты для: " + filename);
        }
    }

    private static Date parseDateFromFilename(String filename) {
        try {
            if (filename.contains("20230115")) return new SimpleDateFormat("yyyyMMdd").parse("20230115");
            if (filename.contains("2023-02-20")) return new SimpleDateFormat("yyyy-MM-dd").parse("2023-02-20");
            if (filename.contains("15042023")) return new SimpleDateFormat("ddMMyyyy").parse("15042023");
            if (filename.contains("2023-03-10")) return new SimpleDateFormat("yyyy-MM-dd").parse("2023-03-10");
            if (filename.contains("20230401")) return new SimpleDateFormat("yyyyMMdd").parse("20230401");
            if (filename.contains("2023-05-05")) return new SimpleDateFormat("yyyy-MM-dd").parse("2023-05-05");
        } catch (Exception e) {
        }
        return new Date();
    }

    private static void createTestReport(File baseDir) throws IOException {
        File report = new File(baseDir, "TEST_INFO.txt");
        try (FileWriter writer = new FileWriter(report)) {
            writer.write("=== ТЕСТОВАЯ ГАЛЕРЕЯ ===\n\n");
            writer.write("Эта папка создана автоматически для тестирования Gallery Optimizer.\n\n");
            writer.write("Содержимое:\n");
            writer.write("- 8 тестовых файлов\n");
            writer.write("- 2 дубликата (одинаковое содержимое)\n");
            writer.write("- Файлы распределены по вложенным папкам\n");
            writer.write("- Имена файлов содержат даты для тестирования\n\n");
            writer.write("Что тестировать:\n");
            writer.write("1. Сканирование - должно найти 8 файлов\n");
            writer.write("2. Поиск дубликатов - должно найти 2 группы\n");
            writer.write("3. Организация по дате - создаст папки 2023/...\n");
            writer.write("4. Переименование - изменит имена по шаблону\n");
        }
    }

    private static void deleteDirectory(File dir) {
        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    deleteDirectory(file);
                } else {
                    file.delete();
                }
            }
        }
        dir.delete();
    }

    public static void main(String[] args) {
        String basePath = args.length > 0 ? args[0] : ".";
        createTestGallery(basePath);
    }
}
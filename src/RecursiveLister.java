import java.io.File;

public class RecursiveLister {

    // Recursive method to list files
    public static void listFiles(File directory, StringBuilder fileList) {
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    fileList.append("Directory: ").append(file.getAbsolutePath()).append("\n");
                    // Recurse into the subdirectory
                    listFiles(file, fileList);
                } else {
                    fileList.append("File: ").append(file.getAbsolutePath()).append("\n");
                }
            }
        }
    }
}
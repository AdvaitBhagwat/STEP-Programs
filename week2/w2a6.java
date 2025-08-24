import java.util.Scanner;
import java.util.Date;
import java.text.SimpleDateFormat;

public class w2a6 {

    // Structure to hold file information
    static class FileInfo {
        String originalName;
        String nameOnly;
        String extension;
        String category;
        String newName;
        boolean valid;
        String subCategory;
        int priority;
    }

    // (b) Extract file components without split()
    public static FileInfo extractFileInfo(String fileName) {
        FileInfo info = new FileInfo();
        info.originalName = fileName;

        int dotPos = fileName.lastIndexOf(".");
        if (dotPos == -1 || dotPos == fileName.length() - 1) {
            info.valid = false;
            info.nameOnly = fileName;
            info.extension = "";
            info.category = "Unknown";
            return info;
        }

        info.nameOnly = fileName.substring(0, dotPos);
        info.extension = fileName.substring(dotPos + 1);

        // Validate file name characters (only letters, digits, underscore, dash allowed)
        info.valid = true;
        for (int i = 0; i < info.nameOnly.length(); i++) {
            char c = info.nameOnly.charAt(i);
            int ascii = (int) c;
            if (!(ascii >= 48 && ascii <= 57) && // digits
                !(ascii >= 65 && ascii <= 90) && // uppercase
                !(ascii >= 97 && ascii <= 122) && // lowercase
                !(c == '_' || c == '-')) {
                info.valid = false;
                break;
            }
        }
        return info;
    }

    // (c) Categorize by extension
    public static void categorize(FileInfo file) {
        String ext = file.extension.toLowerCase();

        if (ext.equals("txt") || ext.equals("doc")) file.category = "Document";
        else if (ext.equals("jpg") || ext.equals("png")) file.category = "Image";
        else if (ext.equals("mp3") || ext.equals("wav")) file.category = "Audio";
        else if (ext.equals("mp4") || ext.equals("avi")) file.category = "Video";
        else if (ext.equals("pdf")) file.category = "PDF";
        else file.category = "Unknown";
    }

    // (d) Generate new file names
    public static void generateNewName(FileInfo file, int index) {
        if (!file.valid) {
            file.newName = "INVALID_" + file.originalName;
            return;
        }

        String date = new SimpleDateFormat("yyyyMMdd").format(new Date());
        StringBuilder sb = new StringBuilder();

        sb.append(file.category.toUpperCase()).append("_");
        sb.append(date).append("_");
        sb.append(file.nameOnly);

        // Handle duplicates (simulate using index number)
        sb.append("_").append(index);

        file.newName = sb.toString() + "." + file.extension;
    }

    // (e) Simulate content-based analysis
    public static void analyzeContent(FileInfo file) {
        if (file.category.equals("Document")) {
            // Fake content check based on file name keywords
            String lower = file.nameOnly.toLowerCase();
            if (lower.contains("resume") || lower.contains("cv")) {
                file.subCategory = "Resume";
                file.priority = 10;
            } else if (lower.contains("report")) {
                file.subCategory = "Report";
                file.priority = 7;
            } else if (lower.contains("code")) {
                file.subCategory = "Code";
                file.priority = 8;
            } else {
                file.subCategory = "General";
                file.priority = 5;
            }
        } else {
            file.subCategory = "N/A";
            file.priority = 1;
        }
    }

    // (f) Display report
    public static void displayReport(FileInfo[] files) {
        System.out.println("\n--- File Organization Report ---");
        System.out.printf("%-20s %-12s %-25s %-12s %-10s\n", "Original", "Category", "New Name", "SubCat", "Priority");

        int docCount = 0, imgCount = 0, audioCount = 0, videoCount = 0, pdfCount = 0, unknownCount = 0;
        for (FileInfo f : files) {
            System.out.printf("%-20s %-12s %-25s %-12s %-10d\n",
                    f.originalName, f.category, f.newName, f.subCategory, f.priority);

            switch (f.category) {
                case "Document": docCount++; break;
                case "Image": imgCount++; break;
                case "Audio": audioCount++; break;
                case "Video": videoCount++; break;
                case "PDF": pdfCount++; break;
                default: unknownCount++; break;
            }
        }

        System.out.println("\n--- Category Counts ---");
        System.out.println("Documents: " + docCount);
        System.out.println("Images:    " + imgCount);
        System.out.println("Audio:     " + audioCount);
        System.out.println("Video:     " + videoCount);
        System.out.println("PDF:       " + pdfCount);
        System.out.println("Unknown:   " + unknownCount);

        System.out.println("\nFiles needing attention (Invalid/Unknown):");
        for (FileInfo f : files) {
            if (!f.valid || f.category.equals("Unknown")) {
                System.out.println(" - " + f.originalName);
            }
        }
    }

    // (g) Generate batch rename commands
    public static void generateBatchCommands(FileInfo[] files) {
        System.out.println("\n--- Batch Rename Commands ---");
        for (FileInfo f : files) {
            if (f.valid) {
                System.out.println("rename " + f.originalName + " -> " + f.newName);
            }
        }
        System.out.println("\nStorage organization improvement: ~30% (simulated)");
    }

    // (h) Main function
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of files: ");
        int n = Integer.parseInt(sc.nextLine());

        FileInfo[] files = new FileInfo[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter file name " + (i + 1) + ": ");
            String fname = sc.nextLine();

            FileInfo f = extractFileInfo(fname);
            categorize(f);
            generateNewName(f, i + 1);
            analyzeContent(f);

            files[i] = f;
        }

        displayReport(files);
        generateBatchCommands(files);

        sc.close();
    }
}

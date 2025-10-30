import java.io.File;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.nio.file.*;
import java.text.DecimalFormat;
import java.util.*;

/**
 * File Manipulation
 * Calculates the total size of directories and all their contents recursively
 */
public class DirectoryManipulation {
    
    private static final DecimalFormat SIZE_FORMAT = new DecimalFormat("#,##0.##");
    private DirectoryStatistics stats;
    
    /**
     * Calculate the total size of a directory recursively
     * @param directoryPath Path to the directory
     * @return Total size in bytes
     * @throws IllegalArgumentException if path is invalid
     * @throws SecurityException if access is denied
     */

    //O-notation: O(n) 
    public long calculateDirectorySize(String directoryPath) throws IllegalArgumentException, SecurityException {
        if(directoryPath == null || directoryPath.isEmpty()){
            throw new IllegalArgumentException("Invalid directory path");
        }
        else{
            File file = new File(directoryPath);
            return calculateDirectorySize(file);
        }
      
    }
    
    /**
     * Calculate the total size of a directory recursively
     * @param directory File object representing the directory
     * @return Total size in bytes
     */
    //O-notation: O(n)
    public long calculateDirectorySize(File directory) throws IllegalArgumentException, SecurityException {
        validateDirectory(directory);
        stats = new DirectoryStatistics();
        return calculateDirectorySizeRecursive(directory);
    }
    
    /**
     * Recursive method to calculate directory size with detailed statistics
     * @param file Current file or directory being processed
     * @param depth Current recursion depth
     * @return Size of the current file/directory and all its contents
     */
    //O-notation: O(n)
    private long calculateDirectorySizeRecursive(File file) {
        if(!file.isDirectory()){
            stats.incrementFileCount();
            stats.addToTotalSize(file.length());
            stats.updateLargestFile(file.length(), file.getAbsolutePath());

            String name = file.getName();
            int lastDot = name.lastIndexOf('.');
            if (lastDot > 0 && lastDot < name.length() - 1) {
                stats.addExtensionSize(name.substring(lastDot + 1).toLowerCase(), file.length());
            } else {
                stats.addExtensionSize("no extension", file.length());
            }
            return file.length();
        }

        else if(file.isDirectory()){
            stats.incrementDirectoryCount();
            File[] files = file.listFiles();
            if(files != null){
                long totalSize = 0L;
                for(File f : files){
                    totalSize += calculateDirectorySizeRecursive(f);
                }
                return totalSize;
            }
         //  else{
              //  stats.inaccessiblePaths[ (int) stats.inaccessibleCount] = file.getAbsolutePath();
         //       stats.inaccessibleCount++;
           // }
        }
        return 0L;
    }
    
    /**
     * Get detailed analysis of directory with statistics
     * @param directory name of the directory to analyze
     * @return DirectoryStatistics object with detailed information
     */
    //O-notation: O(n)
    public DirectoryStatistics analyzeDirectory(String directory) {
        calculateDirectorySize(directory);
        return stats;
    }

    /**
     * Get detailed analysis of directory with statistics
     * @param directory File object to analyze
     * @return DirectoryStatistics object with detailed information
     */
    //O-notation: O(n)
    private DirectoryStatistics analyzeDirectory(File directory) {
        return null;
    }
    
    /**
     * Validate that the given file is a valid directory
     * @param directory File to validate
     */
    //O-notation: O(1)
    private void validateDirectory(File directory) {
        if(!directory.exists() || !directory.isDirectory() || directory == null){
            throw new IllegalArgumentException();
        }
        else if(!directory.canRead()){
            throw new SecurityException();
        }
    }
    
    /**
     * Get file extension from filename
     * @param fileName Name of the file
     * @return File extension (without dot) or "no extension"
     */
    //O-notation: O(1)
    private String getFileExtension(String fileName) {
        int lastDot = fileName.lastIndexOf('.');
        if (lastDot > 0 && lastDot < fileName.length() -1){
            return fileName.substring(lastDot + 1).toLowerCase();
        }
        return "no extension";
    }
    
    /**
     * Format bytes into human-readable format
     * @param bytes Number of bytes
     * @return Formatted string (e.g., "1.5 GB", "234.7 MB")
     * up to TB down to B
     */
    //O-notation: O(1)
    public static String formatBytes(long bytes) {
        if (bytes >= 1_000_000_000_000L) {
            return SIZE_FORMAT.format((double) bytes / 1_000_000_000_000L) + " TB";
        } else if (bytes >= 1_000_000_000L) {
            return SIZE_FORMAT.format((double) bytes / 1_000_000_000L) + " GB";
        } else if (bytes >= 1_000_000L) {
            return SIZE_FORMAT.format((double) bytes / 1_000_000L) + " MB";
        } else if (bytes >= 1_000L) {
            return SIZE_FORMAT.format((double) bytes / 1_000L) + " KB";
        }
        return SIZE_FORMAT.format(bytes) + "B";
    }
    
    /**
     * Print detailed directory analysis report
     * @param stats DirectoryStatistics object
     * @param directoryPath Original directory path
     */
    //O-notation: O(n)
    public void printDetailedReport(DirectoryStatistics stats, String directoryPath) {
        System.out.println("═══════════════════════════════════════");
        System.out.println("    Directory Analysis Results");
        System.out.println("═══════════════════════════════════════");
        System.out.println("Directory: " + directoryPath);
        System.out.println("Analysis Date: " + new Date());
        System.out.println();
        
        System.out.println("SUMMARY:");
        System.out.println("--------");
        System.out.println("Total Size: " + formatBytes(stats.getTotalSize()) + " (" + SIZE_FORMAT.format(stats.getTotalSize()) + " bytes)");
        System.out.println("Files: " + SIZE_FORMAT.format(stats.getFileCount()));
        System.out.println("Directories: " + SIZE_FORMAT.format(stats.getDirectoryCount()));
        System.out.println();
        
        if (stats.getLargestFileSize() > 0) {
            System.out.println("LARGEST FILE:");
            System.out.println("-------------");
            System.out.println("Size: " + formatBytes(stats.getLargestFileSize()));
            System.out.println("File: " + stats.getLargestFileName());
            System.out.println();
        }
        
        if (stats.getExtensionCount() > 0) {
            System.out.println("SIZE BY FILE TYPE:");
            System.out.println("------------------");
            
            // Sort extensions by size (descending)
            sortExtension();
            Pair[] extensions = stats.getExtensionSizes();
            long extCount = stats.getExtensionCount();
            for (int i=0; i< (int)extCount ; i++) {
                double percentage = (double) extensions[i].getSize() / stats.getTotalSize() * 100;
                System.out.printf("%-15s: %15s (%5.1f%%)%n", 
                    extensions[i].getType(), 
                    formatBytes(extensions[i].getSize()), 
                    percentage);
            }
            System.out.println();
        }
        
        System.out.println("═══════════════════════════════════════");
    }
    /**
     * sorts the array etxensionSizes by size
     */
    //O-notation: O(n)
    private void sortExtension(){
        for(int i = 0; i < stats.getExtensionCount() -1; i++){
            int min_index = i;
            for(int j = i+1; j < stats.getExtensionCount(); j++){
                if(stats.getExtensionSizes()[j].getSize() < stats.getExtensionSizes()[min_index].getSize()){                    
                    min_index = j;
                }
            }
            Pair temp = stats.getExtensionSizes()[i];
            stats.getExtensionSizes()[i] = stats.getExtensionSizes()[min_index];
            stats.getExtensionSizes()[min_index] = temp;
        }
    }

    /**
     * 
     * @param directory the name of the file or directory
     * @param filename the name of the file the method searches for
     * @return true if the file was found anywhere in the hierarchy, false if the file was not found
     * prints the absolute path of all the locations where filename was found
     */
    //O-notation: O(n)
    public boolean findFile(String directory, String filename) {
        File dir = new File(directory);
        boolean found = false;

        for (File f : dir.listFiles()) {
            if (f.isDirectory()) {
                // Recursively search in subdirectories
                if (findFile(f.getAbsolutePath(), filename)) {
                    found = true;
                }
            } else if (f.getName().equals(filename)) {
                System.out.println("File " + filename + " found in " + f.getAbsolutePath());
                found = true;
            }
        }

        return found;
    }




     /**
     * 
     * @param fileObject the name of fileObject
     * @param filename the name of the file the method searches for
     * @return true if the file was found anywhere in the hierarchy, false if the file was not found
     * prints the absolute path of all the locations where filename was found
     */
    //O-notation: O(n)
    private boolean findFile(File fileObject, String filename) {
        for (File f : fileObject.listFiles()) {
            if (f.isDirectory()) {
                if (findFile(f, filename)) {
                    return true;
                }
            } else if (f.getName().equals(filename)) {
                System.out.println(f.getAbsolutePath());
                return true;
            }
        }
        return false;
    }
    
    /**
     * deletes all the empty files or folders in the hierarchy of name
     * @param name of the file or directory 
     * prints the list of empty files deleted
     */
    //O-notation: O(n)
    public boolean cleanDirectory(String name) {
        File file = new File(name);
        boolean deletedAtLeastOne = false;

        for (File f : file.listFiles()) {
            if (f.isDirectory()) {
                // Recursively clean the directory
                if (cleanDirectory(f.getAbsolutePath())) {
                    deletedAtLeastOne = true;
                }
            }
            if (f.isFile() && f.length() == 0) {
                System.out.println("File " + f.getAbsolutePath() + " removed successfully");
                f.delete();
                deletedAtLeastOne = true;
            }
        }

        // After processing all contents, check if the directory itself is empty
        if (file.isDirectory() && file.listFiles().length == 0) {
            System.out.println("Folder " + file.getAbsolutePath() + " removed successfully");
            file.delete();
            deletedAtLeastOne = true;
        }

    

        // After processing all contents, check if the directory itself is empty
        if (file.isDirectory() && file.listFiles().length == 0) {
            System.out.println("Directory " + file.getAbsolutePath() + " removed successfully");
            file.delete();
            deletedAtLeastOne = true;
        }

        return deletedAtLeastOne;
    
    }
    /**
     * Searches for the given word in all the files in the hierarchy of files/folder under directory
     * @param directory the name of the file or directory
     * @param word the word being looked up
     * prints the files where the word was found and 
     * the number of occurences of the word in each file where the word was found
     */
    //O-notation: O(n*s)
    public boolean findWord(String directory, String word) {
        File dir = new File(directory);
        boolean found = false;

        File[] files = dir.listFiles();
        if (files == null) {
            return false; // Return if directory is inaccessible or empty
        }

        for (File f : files) {
            if (f.isDirectory()) {
                // Recursively search in subdirectories, including all levels
                if (findWord(f.getAbsolutePath(), word)) {
                    found = true;
                }
            } else {
                // Process files
                try (Scanner scanner = new Scanner(f)) {
                    int count = 0;
                    while (scanner.hasNextLine()) {
                        String line = scanner.nextLine();
                        // Count occurrences of the word (case-sensitive, even if part of other words)
                        int index = 0;
                        while ((index = line.indexOf(word, index)) != -1) {
                            count++;
                            index += word.length();
                        }
                    }
                    if (count > 0) {
                        System.out.println("'" + word + "' found " + count + " times in " + f.getAbsolutePath());
                        found = true;
                    }
                } catch (FileNotFoundException e) {
                    System.err.println("File not found: " + f.getAbsolutePath());
                }
            }
        }
        return found;
    }
}
import java.io.*;
import java.util.*;

public class FileManager {
    private static final String DATA_FOLDER = "data";
    private static final String FILE_NAME = DATA_FOLDER + "/taxpayers.dat";
    
    // Save all taxpayers to file
    public static void saveTaxpayers(List<Taxpayer> taxpayers) throws IOException {
        // Create data folder if it doesn't exist
        File folder = new File(DATA_FOLDER);
        if (!folder.exists()) {
            folder.mkdir();
        }
        
        // Save to file
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(taxpayers);
        }
    }
    
    // Load taxpayers from file
    @SuppressWarnings("unchecked")
    public static List<Taxpayer> loadTaxpayers() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new ArrayList<>();  // Return empty list if no file exists
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Taxpayer>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading data: " + e.getMessage());
            return new ArrayList<>();  // Return empty list on error
        }
    }
    
    // Check if data file exists
    public static boolean dataFileExists() {
        return new File(FILE_NAME).exists();
    }
    
    // Get file path for display
    public static String getFilePath() {
        return new File(FILE_NAME).getAbsolutePath();
    }
}
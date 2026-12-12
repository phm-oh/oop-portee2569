import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ReceiptFileManager {
    private static final String CSV_HEADER = "Timestamp,Item Summary,Discount (%),Final Total (THB)";
    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final Path csvPath;

    public ReceiptFileManager() {
        this("data/sales_history.csv");
    }

    public ReceiptFileManager(String filePath) {
        this.csvPath = Paths.get(filePath);
    }

    public boolean saveTransaction(String itemSummary, double discountPercent, double finalTotal) {
        try {
            Path parent = csvPath.getParent();
            if (parent != null && Files.notExists(parent)) {
                Files.createDirectories(parent);
            }

            boolean needsHeader = Files.notExists(csvPath) || Files.size(csvPath) == 0;
            String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
            String escapedSummary = escapeCsv(itemSummary);

            try (BufferedWriter writer = Files.newBufferedWriter(
                    csvPath,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND)) {
                if (needsHeader) {
                    writer.write(CSV_HEADER);
                    writer.newLine();
                }
                writer.write(String.format("%s,%s,%.2f,%.2f",
                        timestamp, escapedSummary, discountPercent, finalTotal));
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.err.println("Failed to save transaction to CSV: " + e.getMessage());
            return false;
        }
    }

    public List<String> readSalesHistory() {
        List<String> records = new ArrayList<>();
        if (Files.notExists(csvPath)) {
            return records;
        }

        try (BufferedReader reader = Files.newBufferedReader(csvPath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    records.add(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Failed to read sales history from CSV: " + e.getMessage());
        }
        return records;
    }

    public String getFilePath() {
        return csvPath.toAbsolutePath().toString();
    }

    private String escapeCsv(String value) {
        if (value == null) {
            return "\"\"";
        }
        String sanitized = value.replace("\"", "\"\"");
        return "\"" + sanitized + "\"";
    }
}

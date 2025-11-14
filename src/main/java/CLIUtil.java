import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Scanner;

public class CLIUtil {
    public static String getFileContent(Scanner scanner) {
        String content = null;

        while (true) {
            System.out.print("Enter text file path: ");
            String filePath = scanner.nextLine();

            try {
                content = Files.readString(Path.of(filePath));
                break;
            } catch (NoSuchFileException e) {
                System.out.println("File does not exist. Please try again.");
            } catch (IOException e) {
                System.out.println("Error reading file: " + e.getMessage());
                System.out.println("Please try again.");
            }
        }

        return content;
    }

    public static Font loadFontForEdit(Scanner scanner) {
        Font font = null;
        while (true) {
            System.out.print("Enter font file path: ");
            String fontFilePath = scanner.nextLine();

            try {
                font = new Font(fontFilePath);
                break;
            } catch (IOException e) {
                System.out.println("Error loading font: " + e.getMessage());
                System.out.println("Please try again.");
            }
        }
        return font;
    }

    public static Font loadFontForUse(Scanner scanner, String text) {
        Font font = null;
        while (true) {
            boolean allGlyphsPresent = true;
            font = loadFontForEdit(scanner);
            for (char c : text.toCharArray()) {
                if (!Character.isWhitespace(c) && !Character.isISOControl(c) && !font.hasGlyph(c)) {
                    System.out.println("Font is missing glyph for character: '" + c + "'");
                    System.out.println("Please load a different font.");
                    allGlyphsPresent = false;
                    font = null;
                    break;
                }
            }
            if (allGlyphsPresent) {
                break;
            }
        }
        return font;
    }
}

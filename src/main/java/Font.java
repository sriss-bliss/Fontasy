import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

public class Font {
    private String filename;
    Set<Glyph> glyphs;

    public Font() {
        this.glyphs = new HashSet<>();
    }

    public Font(String filename) throws IOException {
        this();
        this.filename = filename;
        Path path = Path.of(filename);

        // If file doesn't exist, do nothing
        if (!Files.exists(path)) {
            return;
        }

        // Load font from file
        String content = Files.readString(path);
        String[] lines = content.split("\n");
        for (String line : lines) {
            // Skip empty lines
            if (line.trim().isEmpty()) continue;

            Glyph glyph = new Glyph(line);
            glyphs.add(glyph);
        }
    }


    public boolean hasGlyph(char character) {
        return glyphs.contains(new Glyph(character));
    }

    public Glyph getGlyph(char character) {
        for (Glyph glyph : glyphs) {
            if (glyph.getCharacter() == character) {
                return glyph;
            }
        }
        return null;
    }

    public void addGlyph(Glyph glyph) {
        glyphs.add(glyph);
    }

    public void saveToFile() throws IOException {
        // Fonts are saved as space separated values
        // Each line contains a character followed by its positions
        StringBuilder sb = new StringBuilder();
        for (Glyph glyph : glyphs) {
            sb.append(glyph.getCharacter());
            for (Position pos : glyph.getPositions()) {
                sb.append(" ").append(pos.x()).append(" ").append(pos.y());
            }
            sb.append("\n");
        }
        Files.writeString(Path.of(filename), sb, StandardCharsets.UTF_8);

    }
}

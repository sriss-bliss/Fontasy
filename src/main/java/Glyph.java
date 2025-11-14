
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Glyph {
    private char character;
    private List<Position> positions;

    public Glyph() {
        this.positions = new ArrayList<>(1024);
    }

    public Glyph(char character) {
        this();
        this.character = character;
    }

    public Glyph(String line) throws InvalidFontFileException {
        this();
        String[] parts = line.split(" ");
        character = parts[0].charAt(0);

        if (parts.length % 2 == 0) {
            throw new InvalidFontFileException("Invalid font file");
        }

        for (int i = 1; i < parts.length; i += 2) {
            int x = Integer.parseInt(parts[i]);
            int y = Integer.parseInt(parts[i + 1]);
            addPosition(new Position(x, y));
        }
    }

    public char getCharacter() {
        return character;
    }

    public void addPosition(Position position) {
        this.positions.add(position);
    }

    public void removePosition(Position position) {
        this.positions.remove(position);
    }

    public List<Position> getPositions() {
        // unmodifiable list to prevent external modification
        return List.copyOf(positions);
    }

    public void fillGrid(int[][] grid) {
        // Empty the grid first
        for (int[] row : grid) {
            Arrays.fill(row, 0);
        }

        // Expects grid to be large enough to hold all positions
        // Fills the grid with 1s at the positions of the glyph
        for (Position pos : positions) {
            grid[pos.x()][pos.y()] = 1;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o instanceof Glyph glyph) {
            return character == glyph.character;
        }
        return false;

    }

    @Override
    public int hashCode() {
        return Character.hashCode(character);
    }

}

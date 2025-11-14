import java.util.LinkedList;
import java.util.List;

public class AnimatedTextPage extends TextPage {
    private int frameCount;
    private List<Position> positions;

    public AnimatedTextPage() {
        frameCount = 0;
        positions = new LinkedList<>();
    }


    @Override
    public void populatePositions() {
        int cols = pageWidth / glyphWidth;
        int rows = pageHeight / glyphHeight;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isWhitespace(c) || Character.isISOControl(c)) {
                continue; // Skip whitespace and control characters
            }

            int col = i % cols;
            int row = i / cols;
            if (row >= rows) {
                break; // No more space on the page
            }

            Glyph glyph = font.getGlyph(c);
            for (Position pos : glyph.getPositions()) {
                int pageX = col * glyphWidth + pos.x();
                int pageY = row * glyphHeight + pos.y();
                positions.add(new Position(pageX, pageY));
            }
        }
    }



    @Override
    public int[][] renderPage() {
        int[][] pageGrid = new int[pageWidth][pageHeight];
        for (int i = 0; i < frameCount; i++) {
            if (i >= positions.size()) {
                frameCount = 0;
                break;
            }
            Position pos = positions.get(i);
            pageGrid[pos.x()][pos.y()] = 1;
        }
        frameCount += 5;
        return pageGrid;
    }
}

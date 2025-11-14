public class PixelTextPage extends TextPage {
    private int[][] positions;

    @Override
    public void populatePositions() {
        if (positions != null) {
            return; // Positions already populated
        }
        positions = new int[pageWidth][pageHeight];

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
            int[][] glyphGrid = new int[glyphWidth][glyphHeight];
            glyph.fillGrid(glyphGrid);

            // Copy glyph grid into page grid
            for (int x = 0; x < glyphWidth; x++) {
                for (int y = 0; y < glyphHeight; y++) {
                    int pageX = col * glyphWidth + x;
                    int pageY = row * glyphHeight + y;
                    if (pageX < pageWidth && pageY < pageHeight) {
                        positions[pageX][pageY] = glyphGrid[x][y];
                    }
                }
            }
        }
    }

    @Override
    public int[][] renderPage() {
        return positions;
    }
}

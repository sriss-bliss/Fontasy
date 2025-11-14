public abstract class TextPage {
    Font font;
    String text;
    int pageWidth;
    int pageHeight;
    int glyphWidth;
    int glyphHeight;

    public void setFont(Font font) {
        this.font = font;
    }

    public void setPageDimension(int width, int height) {
        pageWidth = width;
        pageHeight = height;
    }

    public void setGlyphDimension(int width, int height) {
        glyphWidth = width;
        glyphHeight = height;
    }

    public void setText(String text) {
        this.text = text;
    }


    public abstract void populatePositions();
    public abstract int[][] renderPage();
}
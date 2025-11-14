import processing.core.PApplet;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class TextAnimator extends PApplet {
    private static TextPage page;
    private static final int GLYPH_DIMENSION = 32;
    private static final int PAGE_WIDTH = GLYPH_DIMENSION * 20;
    private static final int PAGE_HEIGHT = GLYPH_DIMENSION * 10;

    @Override
    public void settings() {
        size(PAGE_WIDTH, PAGE_HEIGHT);
    }

    @Override
    public void draw() {
        background(255);
        int[][] grid = page.renderPage();
        noStroke();
        for (int x = 0; x < PAGE_WIDTH; x++) {
            for (int y = 0; y < PAGE_HEIGHT; y++) {
                if (grid[x][y] == 1) {
                    fill(0);
                    rect(x, y, 1, 1);
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String content = CLIUtil.getFileContent(scanner);
        Font font = CLIUtil.loadFontForUse(scanner, content);

        page = new AnimatedTextPage();
        page.setFont(font);
        page.setPageDimension(PAGE_WIDTH, PAGE_HEIGHT);
        page.setGlyphDimension(GLYPH_DIMENSION, GLYPH_DIMENSION);
        page.setText(content);
        page.populatePositions();

        PApplet.main("TextAnimator");
    }
}

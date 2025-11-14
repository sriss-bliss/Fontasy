import processing.core.PApplet;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TextImager extends PApplet {

    private static TextPage page;
    private static final int GLYPH_DIMENSION = 32;
    private static final int PAGE_WIDTH = GLYPH_DIMENSION * 20;
    private static final int PAGE_HEIGHT = GLYPH_DIMENSION * 10;
    private int[][] grid;

    @Override
    public void settings() {
        size(PAGE_WIDTH, PAGE_HEIGHT);
    }

    @Override
    public void setup() {
        background(255);
        grid = page.renderPage();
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

    public static void saveAsPPM(int[][] data) throws IOException {
        int w = data.length;
        int h = data[0].length;

        String timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String filename = "image_" + timestamp + ".ppm";

        try (FileOutputStream out = new FileOutputStream(filename)) {
            String header = String.format("P6\n%d %d\n1\n", w, h);
            out.write(header.getBytes());
            byte[] white = new byte[]{1, 1, 1};
            byte[] black = new byte[]{0, 0, 0};

            for (int y = 0; y < h; y++) {
                for (int x = 0; x < w; x++) {
                    out.write(data[x][y] == 1 ? black : white);
                }
            }
        }
    }

    @Override
    public void draw() {}

    @Override
    public void keyPressed() {
        try {
            saveAsPPM(grid);
            System.out.println("Image saved as PPM file.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String content = CLIUtil.getFileContent(scanner);
        Font font = CLIUtil.loadFontForUse(scanner, content);

        page = new PixelTextPage();
        page.setFont(font);
        page.setPageDimension(PAGE_WIDTH, PAGE_HEIGHT);
        page.setGlyphDimension(GLYPH_DIMENSION, GLYPH_DIMENSION);
        page.setText(content);
        page.populatePositions();

        PApplet.main("TextImager");
    }
}

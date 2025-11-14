import processing.core.PApplet;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class FontCreator extends PApplet {
    private static char[] chars;
    private static int index = 0;
    private static Font font;

    private Glyph currentGlyph;

    private static final int CELL_SIZE = 20;
    private static final int GRID_SIZE = 32;

    @Override
    public void settings() {
        size(CELL_SIZE * GRID_SIZE, CELL_SIZE * GRID_SIZE);
    }

    @Override
    public void setup() {
        index = -1;
        moveToNextCharacter();
        currentGlyph = new Glyph(chars[index]);
    }

    @Override
    public void draw() {
        // Get current glyph grid
        int[][] grid = new int[GRID_SIZE][GRID_SIZE];
        currentGlyph.fillGrid(grid);

        // Draw grid
        background(255);
        noStroke();
        for (int x = 0; x < GRID_SIZE; x++) {
            for (int y = 0; y < GRID_SIZE; y++) {
                if (grid[x][y] == 1) {
                    fill(0);
                } else {
                    fill(255);
                }
                rect(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
            }
        }

        // Draw ruled lines
        stroke(0, 0, 255, 50);
        for (int i = 1; i < 4; i++) {
            float y = i * (height / 4.0f);
            line(0, y, width, y);
        }


        // Draw character at top-left corner (spanning 4x4 cells)
        fill(255, 0, 0, 100);
        textSize(CELL_SIZE * 4);
        textAlign(LEFT, TOP);
        text(currentGlyph.getCharacter(), 0, 0);
    }

    @Override
    public void mouseDragged() {
        int x = mouseX / CELL_SIZE;
        int y = mouseY / CELL_SIZE;

        if (mouseButton == LEFT) {
            currentGlyph.addPosition(new Position(x, y));
        } else if (mouseButton == RIGHT) {
            currentGlyph.removePosition(new Position(x, y));
        }
    }

    private void moveToNextCharacter() {
        while (++index < chars.length) {
            char c = chars[index];
            if (!Character.isWhitespace(c) && !Character.isISOControl(c) && !font.hasGlyph(c)) {
                break;
            }
        }
    }

    @Override
    public void keyPressed() {
        if (keyCode != ENTER) {
            return;
        }

        // Save current glyph to font and move to next
        font.addGlyph(currentGlyph);
        moveToNextCharacter();

        if (index >= chars.length) {
            // Save font and exit
            try {
                font.saveToFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            exit();
        } else {
            currentGlyph = new Glyph(chars[index]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String content = CLIUtil.getFileContent(scanner);
        FontCreator.font = CLIUtil.loadFontForEdit(scanner);
        FontCreator.chars = content.toCharArray();
        boolean hasCharactersToCreate = false;
        for (char c : chars) {
            if (!Character.isWhitespace(c) && !Character.isISOControl(c) && !font.hasGlyph(c)) {
                hasCharactersToCreate = true;
                break;
            }
        }
        if (!hasCharactersToCreate) {
            System.out.println("All characters already exist in the font. Nothing to create.");
            return;
        }
        PApplet.main("FontCreator");
    }
}

package comp1140.ass2.gui;

import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;

public class Tile extends Rectangle {

    public Tile(int x, int y) {
        setWidth(Viewer.TILE_SIZE - Viewer.BORDER_OFFSET);
        setHeight(Viewer.TILE_SIZE - Viewer.BORDER_OFFSET);
        setFill(Color.WHITE);

        relocate(x * Viewer.TILE_SIZE + Viewer.BORDER_OFFSET, y * Viewer.TILE_SIZE + Viewer.BORDER_OFFSET);
    }
}

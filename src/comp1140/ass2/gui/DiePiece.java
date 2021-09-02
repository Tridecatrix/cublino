package comp1140.ass2.gui;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Objects;

import static java.lang.Character.getNumericValue;

public class DiePiece extends ImageView {
    private static final String URI_BASE = "assets/";

    public DiePiece(char orientation, char x, char y) {
        Image image = getImage(orientation);
        setImage(image);
        setFitHeight(Viewer.TILE_SIZE);
        setFitWidth(Viewer.TILE_SIZE);
        setLayoutX(Viewer.TILE_SIZE * (x - 97) + 1);
        setLayoutY(Viewer.TILE_SIZE * (7 - getNumericValue(y)));
    }

    public Image getImage(char orientation) {
        String color;
        String number = "6";
        if (orientation > 90) {
            color = "b";
            orientation -= 32;
        } else {
            color = "w";
        }
        
        for (int i = 0; i < 6; i++) {
            if (orientation < 69 + 4 * i) {
                number = Integer.toString(i+1);
                break;
            }
        }

        return new Image(Objects.requireNonNull(DiePiece.class.getResource(
                URI_BASE + color + number + ".png")).toString()
        );
    }
}

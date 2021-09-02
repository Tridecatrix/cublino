package comp1140.ass2.gui;

import comp1140.ass2.Cublino;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.awt.*;


/**
 * A very simple viewer for piece placements in the Cublino game.
 * <p>
 * NOTE: This class is separate from your main game class.  This
 * class does not play a game, it just illustrates various piece
 * placements.
 */
public class Viewer extends Application {

    /* board layout */
    private static final int VIEWER_WIDTH = 933;
    private static final int VIEWER_HEIGHT = 700;

    public static final int TILE_SIZE = 75;
    public static final int V_TILES = 7;
    public static final int H_TILES = 7;
    public static final int BORDER_OFFSET = 2;

    private final Group root = new Group();
    private final Group controls = new Group();
    private final Pane board = new Pane();
    private final Group tileGroup = new Group();
    private final Group dieGroup = new Group();
    private TextField textField;


    /**
     * Draw a placement in the window, removing any previously drawn one
     *
     * @param placement A valid placement string
     */
    void makePlacement(String placement) {
        dieGroup.getChildren().clear();
        board.getChildren().clear();

        if (Cublino.isStateValid(placement)) {
            for (int i = 1, n = placement.length(); i < n; i += 3) {
                DiePiece die = new DiePiece(placement.charAt(i), placement.charAt(i+1), placement.charAt(i+2));
                dieGroup.getChildren().add(die);
            }
        }

        board.getChildren().add(tileGroup);
        board.getChildren().add(dieGroup);
    }

    /**
     * Create a basic text field for input and a refresh button.
     */
    private void makeControls() {
        Label label1 = new Label("Placement:");
        textField = new TextField();
        textField.setPrefWidth(300);
        Button refresh = new Button("Refresh");
        refresh.setOnAction(actionEvent -> {
                makePlacement(textField.getText());
                textField.clear();
        });
        HBox hb = new HBox();
        hb.getChildren().addAll(label1, textField, refresh);
        hb.setSpacing(10);
        hb.setLayoutX(230);
        hb.setLayoutY(VIEWER_HEIGHT - 50);
        controls.getChildren().add(hb);
    }


    public void makeBoard() {

        for (int i = 0; i < V_TILES; i++) {
            for (int j = 0; j < H_TILES; j++) {
                Tile tile = new Tile(i, j);

                tileGroup.getChildren().add(tile);

            }
        }

        board.setPrefSize(H_TILES * TILE_SIZE + BORDER_OFFSET, V_TILES * TILE_SIZE + BORDER_OFFSET);
        board.setStyle("-fx-background-color: black;");
        board.getChildren().add(tileGroup);
        board.setLayoutX((VIEWER_WIDTH - (TILE_SIZE * H_TILES)) / 2.0);
        board.setLayoutY(20);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("Cublino Viewer");
        Scene scene = new Scene(root, VIEWER_WIDTH, VIEWER_HEIGHT);

        makeBoard();

        root.getChildren().addAll(controls, board);

        makeControls();

        primaryStage.setScene(scene);
        primaryStage.show();
    }

}

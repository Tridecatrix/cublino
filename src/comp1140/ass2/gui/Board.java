package comp1140.ass2.gui;

import comp1140.ass2.*;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.scene.text.*;

public class Board extends Application {

    private static final int VIEW_WIDTH = 933;
    private static final int VIEW_HEIGHT = 700;

    public static final int TILE_SIZE = 75;
    public static final int V_TILES = 7;
    public static final int H_TILES = 7;
    public static final int BORDER_OFFSET = 2;

    private final Pane board = new Pane();
    private final Group tileGroup = new Group();
    private final Group dieGroup = new Group();

    private final Text playerTurn = new Text("'s Turn.");

    private final Group root = new Group();

    public void makeBoard() {

        for (int i = 0; i < Viewer.V_TILES; i++) {
            for (int j = 0; j < H_TILES; j++) {
                Tile tile = new Tile(i, j);

                tileGroup.getChildren().add(tile);

            }
        }

        board.setPrefSize(H_TILES * TILE_SIZE + BORDER_OFFSET, V_TILES * TILE_SIZE + BORDER_OFFSET);
        board.setStyle("-fx-background-color: black;");
        board.getChildren().add(tileGroup);
        board.setLayoutX(75);
        board.setLayoutY(20);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Cublino");
        Scene scene = new Scene(root, VIEW_WIDTH, VIEW_HEIGHT);

        makeBoard();

        root.getChildren().add(board);

        primaryStage.setScene(scene);
        primaryStage.show();
    }
}

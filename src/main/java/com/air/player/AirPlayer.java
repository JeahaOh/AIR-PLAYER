package com.air.player;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;
import javafx.util.Duration;

public class AirPlayer extends Application {
    private static String videoUri;
    private MediaPlayer mediaPlayer;

    public static void setVideoUri(String uri) {
        videoUri = uri;
    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        try {
            Media media = new Media(videoUri);
            mediaPlayer = new MediaPlayer(media);
            MediaView mediaView = new MediaView(mediaPlayer);

            mediaView.setPreserveRatio(true);
            StackPane root = new StackPane(mediaView);
            root.setStyle("-fx-background-color: black;");

            Scene scene = new Scene(root, 1280, 720);
            mediaView.fitWidthProperty().bind(scene.widthProperty());
            mediaView.fitHeightProperty().bind(scene.heightProperty());

            scene.setOnKeyPressed(e -> {
                switch (e.getCode()) {
                    case SPACE -> {
                        if (mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
                            mediaPlayer.pause();
                        } else {
                            mediaPlayer.play();
                        }
                    }
                    case ESCAPE -> closeApp();
                    case RIGHT -> mediaPlayer.seek(mediaPlayer.getCurrentTime().add(Duration.seconds(5)));
                    case LEFT -> mediaPlayer.seek(mediaPlayer.getCurrentTime().subtract(Duration.seconds(5)));
                    default -> {
                        // No-op
                    }
                }
            });

            stage.setOnCloseRequest(event -> closeApp());

            stage.setTitle("Air-Player");
            stage.setScene(scene);
            stage.setFullScreen(true);
            stage.show();

            mediaPlayer.play();

        } catch (Exception e) {
            System.err.println("재생 중 오류 발생: " + e.getMessage());
            System.exit(1);
        }
    }

    private void closeApp() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.dispose();
        }
        System.out.println("애플리케이션을 안전하게 종료합니다.");
        System.exit(0);
    }
}

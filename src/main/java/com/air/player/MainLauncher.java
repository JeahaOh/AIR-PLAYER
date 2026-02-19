package com.air.player;

import java.io.File;

public class MainLauncher {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("[Error] 영상 파일 경로가 지정되지 않았습니다.");
            printUsage();
            System.exit(1);
        }

        File videoFile = new File(args[0]);
        if (!videoFile.exists() || !videoFile.isFile()) {
            System.err.println("[Error] 파일을 찾을 수 없거나 올바른 파일이 아닙니다: " + args[0]);
            System.exit(1);
        }

        AirPlayer.setVideoUri(videoFile.toURI().toString());
        AirPlayer.main(args);
    }

    private static void printUsage() {
        System.out.println("\n--- Air-Player Help ---");
        System.out.println("명령어: java -jar air-player-all.jar \"파일경로\"");
        System.out.println("단축키:");
        System.out.println("  [SPACE]  : 재생 / 일시정지");
        System.out.println("  [ESC]    : 플레이어 종료");
        System.out.println("  [← / →]  : 5초 뒤로/앞으로 이동");
    }
}

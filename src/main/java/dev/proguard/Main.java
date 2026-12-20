package dev.proguard;

public class Main {
    public static void main(String[] args) {
        System.out.print("=========================================================\n" +
                "  ____      _        ____  _     _      _     _ \n" +
                " / ___|__ _| | _____/ ___|| |__ (_) ___| | __| |\n" +
                "| |   / _` | |/ / _ \\___ \\| '_ \\| |/ _ \\ |/ _` |\n" +
                "| |__| (_| |   <  __/___) | | | | |  __/ | (_| |\n" +
                " \\____\\__,_|_|\\_\\___|____/|_| |_|_|\\___|_|\\__,_|\n"+
                " Author: " + CakeShield.AUTHORS + "Versions: " + CakeShield.VERSIONS + "\n" +
                "=========================================================");
        CakeShield.initClient(args);
    }
}
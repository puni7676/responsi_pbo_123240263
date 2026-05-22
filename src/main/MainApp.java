package main;

import main.FrameKaryawan;

import javax.swing.SwingsUtilities;

public class MainApp {

    public static void main(String[] args) {
        SwingsUtilities.invokerLater()) -> new FrameKaryawan().start());
    }
}
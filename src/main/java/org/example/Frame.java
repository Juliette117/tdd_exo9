package org.example;

import jdk.jshell.spi.ExecutionControl;

import java.util.List;

public class Frame {
    private int score;
    private boolean lastFrame;
    private IGenerateur generateur;
    private List<Roll> rolls;

    public Frame(IGenerateur generateur, boolean lastFrame) {
        this.lastFrame = lastFrame;
        this.generateur = generateur;
    }

    public boolean makeRoll(){
        int pins = generateur.randomPin(10);
        score += pins;
        return true;
    }

    public int getScore() {
        return score;
    }
}

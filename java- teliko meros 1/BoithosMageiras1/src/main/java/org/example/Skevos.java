package org.example;

public class Skevos {

    private String onoma;

    // constructor
    public Skevos(String onoma) {
        this.onoma = onoma;
    }

    // getter και setter
    public String getOnoma() {
        return onoma;
    }

    public void setOnoma(String onoma) {
        this.onoma = onoma;
    }

    @Override
    public String toString() {
        return onoma;
    }

}


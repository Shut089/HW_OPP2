package ru.netology.service.Radio;

public class Radio {

    private int currentStation;
    private int currentVolume;


    public int getCurrentStation() {
        return currentStation;
    }

    public int getCurrentVolume() {
        return currentVolume;
    }


    public void setCurrentStation(int newStation) {
        if (newStation >= 0) {
            if (newStation <= 9) {
                currentStation = newStation;
            }
        }
    }


    public void next() {
        if (currentStation == 9) {
            currentStation = 0;
            return;
        }
        currentStation = currentStation + 1;
    }


    public void prev() {
        if (currentStation == 0) {
            currentStation = 9; // Цикл 0 -> 9
        } else {
            currentStation = currentStation - 1;
        }
    }


    public void increaseVolume() {
        if (currentVolume < 100) {
            currentVolume = currentVolume + 1;
        }

    }


    public void decreaseVolume() {
        if (currentVolume > 0) {
            currentVolume = currentVolume - 1;
        }

    }
}
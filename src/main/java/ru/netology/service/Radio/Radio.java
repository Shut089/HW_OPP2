package ru.netology.service.Radio;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class Radio {

    private int currentStation;
    private int currentVolume;
    private int stationCount;

    public Radio() {
        this(10);
    }

    public Radio(int count) {
        if (count < 1) {
            this.stationCount = 10;
        } else {
            this.stationCount = count;
        }
        this.currentStation = 0;
        this.currentVolume = 0;
    }

    public int getStationsCount() {
        return stationCount;
    }

    public int getCurrentStation() {
        return currentStation;
    }

    public int getCurrentVolume() {
        return currentVolume;
    }


    public void setCurrentStation(int newStation) {
        if (newStation >= 0) {
            if (newStation <= stationCount - 1) {
                currentStation = newStation;
            }
        }
    }


    public void next() {
        if (currentStation == stationCount - 1) {
            currentStation = 0;
            return;
        }
        currentStation = currentStation + 1;
    }


    public void prev() {
        int maxStation = stationCount - 1;
        if (currentStation == 0) {
            currentStation = maxStation;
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
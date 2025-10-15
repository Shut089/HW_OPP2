package ru.netology.service.Radio;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RadioTest {

    @Test
    void nextStationNormal() {
        Radio radio = new Radio();
        radio.setCurrentStation(5);
        int expected = 6;

        radio.next();
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void nextStationMax() {
        Radio radio = new Radio();
        radio.setCurrentStation(8);
        int expected = 9;

        radio.next();
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void nextStationZero() {
        Radio radio = new Radio(10);
        radio.setCurrentStation(9);
        int expected = 0;

        radio.next();
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }


    @Test
    void prevStationNormal() {
        Radio radio = new Radio(10);
        radio.setCurrentStation(5);
        int expected = 4;

        radio.prev();
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void prevStationMin() {
        Radio radio = new Radio(10);
        radio.setCurrentStation(1);
        int expected = 0;

        radio.prev();
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void prevStationMinZero() {
        Radio radio = new Radio(10);
        radio.setCurrentStation(0);
        int expected = 9;

        radio.prev();
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }


    @Test
    void setStationSet() {
        Radio radio = new Radio(10);
        int expected = 7;

        radio.setCurrentStation(7);
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void setStationMinZero() {
        Radio radio = new Radio(10);
        int expected = 0;

        radio.setCurrentStation(0);
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void setStationMax() {
        Radio radio = new Radio(10);
        radio.setCurrentStation(5);
        int expected = 5;

        radio.setCurrentStation(10);
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void setStationMin() {
        Radio radio = new Radio(10);
        radio.setCurrentStation(5);
        int expected = 5;

        radio.setCurrentStation(-1);
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }


    @Test
    void volumeNormal() {
        Radio radio = new Radio();
        for (int i = 0; i < 50; i++) {
            radio.increaseVolume();
        }
        int expected = 51;

        radio.increaseVolume();
        int actual = radio.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void volumeMax() {
        Radio radio = new Radio();
        for (int i = 0; i < 100; i++) {
            radio.increaseVolume();
        }
        int expected = 100;

        radio.increaseVolume();
        int actual = radio.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }


    @Test
    void decreaseVolumeNormal() {
        Radio radio = new Radio();
        for (int i = 0; i < 50; i++) {
            radio.increaseVolume();
        }
        int expected = 49;

        radio.decreaseVolume();
        int actual = radio.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void decreaseVolumeMin() {
        Radio radio = new Radio();
        int expected = 0;

        radio.decreaseVolume();
        int actual = radio.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void nextStationMaxN50() {
        Radio radio = new Radio(50);
        radio.setCurrentStation(49);
        int expected = 0;

        radio.next();
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void prevStationMinN50() {
        Radio radio = new Radio(50);
        radio.setCurrentStation(0);
        int expected = 49;

        radio.prev();
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void nextStationNormalN50() {
        Radio radio = new Radio(50);
        radio.setCurrentStation(25);
        int expected = 26;

        radio.next();
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void setStationMaxValidN50() {
        Radio radio = new Radio(50);
        int expected = 49;

        radio.setCurrentStation(49);
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void setStationInvalidOverMaxN50() {
        Radio radio = new Radio(50);
        radio.setCurrentStation(10);
        int expected = 10;

        radio.setCurrentStation(50);
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }


    @Test
    void nextStationCycleN1() {
        Radio radio = new Radio(1);
        radio.setCurrentStation(0);
        int expected = 0;

        radio.next();
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void prevStationCycleN1() {
        Radio radio = new Radio(1);
        radio.setCurrentStation(0);
        int expected = 0;

        radio.prev();
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void setStationInvalidN1() {
        Radio radio = new Radio(1);
        int expected = 0;

        radio.setCurrentStation(1);
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void checkValidConstructor() {
        Radio radio = new Radio(77);
        int actual = radio.getStationsCount();

        int expected = 77;
        Assertions.assertEquals(expected, actual);
    }
    @Test
    void checkInvalidConstructor() {
        Radio radio = new Radio(0);
        int expected = 10;

        int actual = radio.getStationsCount();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void checkDefaultConstructor() {
        Radio radio = new Radio();
        int expected = 10;

        int actual = radio.getStationsCount();

        Assertions.assertEquals(expected, actual);
    }

}


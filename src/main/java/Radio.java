import lombok.Getter;

public class Radio {
    private int currentRadioStation;
    private int volume;
    final private int maxRadioStation;

    public Radio() {
        this.maxRadioStation = 9;
    }

    public Radio (int stationsCount) {
        this.maxRadioStation = stationsCount - 1;
    }

    // Getters, setters
    public int getCurrentRadioStation() {
        return currentRadioStation;
    }

    public int getCurrentVolume() {
        return volume;
    }

    public void setCurrentRadioStation(int newCurrentRadioStation) {
        if (newCurrentRadioStation < 0) {
            return;
        }

        if (newCurrentRadioStation > maxRadioStation) {
            return;
        }

        currentRadioStation = newCurrentRadioStation;
    }

    public void setCurrentVolume(int newVolume) {
        if (newVolume < 0) {
            return;
        }

        if (newVolume > 100) {
            return;
        }

        volume = newVolume;
    }

    // public methods

    public void next() {
        if (currentRadioStation == maxRadioStation) {
            currentRadioStation = 0;
        } else {
            currentRadioStation += 1;
        }
    }

    public void prev() {
        if (currentRadioStation == 0) {
            currentRadioStation = 9;
        } else {
            currentRadioStation -= 1;
        }
    }

    public void setToMaxRadioStation(){
        currentRadioStation = 9;
    }

    public void increaseVolume() {
        volume = volume < 100 ? volume + 1 : volume;
    }

    public void decreaseVolume() {
        volume = volume < 1 ? volume : volume - 1;
    }
}

package com.EmmaAlmer.WebService_Uppgifter_Lektion_3;

public class Counter {

    int id;
    int value;
    public Counter(int id, int value) {
        this.id = id;
        this.value = value;
    }

    public int getId() {
        return id;
    }

    public int getValue() {
        return value;
    }
}

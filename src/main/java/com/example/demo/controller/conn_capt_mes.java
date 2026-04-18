package com.example.demo.controller;

import com.example.demo.model.Capteur;

public class conn_capt_mes {
    private static Capteur capteurselected;
    public static Capteur getCapteurselected() {
        return capteurselected;
    }
    public static void setCapteurselected(Capteur capteurselected) {
        conn_capt_mes.capteurselected = capteurselected;
    }
}

package com.app.EdgeRacers.model;

import java.util.HashMap;
import java.util.Map;

public class Driver {
    public int id;
    public User user;
    public Map<Integer, Float> lap = new HashMap<>();
    public float bestLapTime;
    public int placement;
}



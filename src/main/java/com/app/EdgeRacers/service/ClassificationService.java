package com.app.EdgeRacers.service;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.app.EdgeRacers.model.Driver;
import com.app.EdgeRacers.model.Race;
import com.app.EdgeRacers.repository.RaceRepository;

public class ClassificationService {
    RaceRepository raceRepository;

    public void getIndividualsClassification(Date minDate, Date maxDate)
    {
        List<Race> races = raceRepository.getRacesByDateRange(minDate, maxDate);
        List<Driver> drivers = new ArrayList<>();
        
        
    }
    
    public int calculationPoints()
    {
        return 0;
    }
}

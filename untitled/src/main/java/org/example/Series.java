package org.example;


import java.util.ArrayList;
import java.util.List;

public class Series  {
     static List<SeriesModel> seriesList = new ArrayList<>();

    public void addSeries(SeriesModel series){
        seriesList.add(series);
    }
    public SeriesModel searchSeries(String id){
        for(SeriesModel s: seriesList){
            if (s.getSeriesId().equalsIgnoreCase(id)){
                return s;
            }
        }
        return null;
    }
    public boolean updateSeries (String id, String name, String age, String episode){
        SeriesModel series = searchSeries(id);
        if (series != null){
            series.setSeriesName(name);
            series.setSeriesAge(age);
            series.setSeriesNumberOfEpisode(episode);
            return true;
        }
        return false;
    }

    public boolean deleteSeries(String id){
        SeriesModel series = searchSeries(id);
        if(series != null){
            seriesList.remove(series);
            return true;
        }
        return false;
    }
    public boolean isValidAge(String ageStr){
        try{
            int age = Integer.parseInt(ageStr);
            return age >= 2 && age <= 18;
        }catch (NumberFormatException e){
            return false;
        }
    }
}


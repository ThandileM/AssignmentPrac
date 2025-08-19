package org.example;

public class SeriesModel {
    public String SeriesId;
    public String SeriesName;
    public String SeriesAge;
    public String SeriesNumberOfEpisode;


    //Constructor
    public SeriesModel(String seriesId,String seriesName, String seriesAge, String seriesNumberOfEpisode){
        this.SeriesId = seriesId;
        this.SeriesName = seriesName;
        this.SeriesAge = seriesAge;
        this.SeriesNumberOfEpisode = seriesNumberOfEpisode;
    }


    //Getters

    public String getSeriesId() {
        return SeriesId;
    }

    public String getSeriesName() {
        return SeriesName;
    }

    public String getSeriesAge() {
        return SeriesAge;
    }

    public String getSeriesNumberOfEpisode() {
        return SeriesNumberOfEpisode;
    }
    //Setters

    public void setSeriesId(String seriesId){
        SeriesId = seriesId;
    }

    public void setSeriesName(String seriesName) {
        SeriesName = seriesName;
    }

    public void setSeriesAge(String seriesAge) {
        SeriesAge = seriesAge;
    }

    public void setSeriesNumberOfEpisode(String seriesNumberOfEpisode) {
        SeriesNumberOfEpisode = seriesNumberOfEpisode;
    }


}

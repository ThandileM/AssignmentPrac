package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class MainTest {
    private Series series;

    @BeforeEach
    public void setUp() {
        series = new Series();
        series.addSeries(new SeriesModel("101", "Gilmore Girls", "13","22"));
        series.addSeries(new SeriesModel("102", "One Tree Hill", "16","21"));
    }

    @Test
    public void testSearchSeries() {
        SeriesModel result = series.searchSeries("101");
        assertNotNull(result, "Series with Series ID: 101 should exist");
        assertEquals("Gilmore Girls", result.getSeriesName());
    }
    @Test
    public void testSearchSeries_NotFound(){
        SeriesModel result = series.searchSeries("S999");
        assertNull(result, "Series with Series ID: S999 was not found");
    }

    @Test
    public void testUpdateSeries() {
        boolean update = series.updateSeries("102","One Tree Hill","16","21");
        assertTrue(update, "Series should be updated");
        assertEquals("One Tree Hill", series.searchSeries("102").getSeriesName());
    }

    @Test
    public void testDeleteSeries() {
        boolean deleted = series.deleteSeries("101");
        assertTrue(deleted, "Series should be deleted");
        assertNull(series.searchSeries("101"));
    }
    @Test
    public void testDeleteSeries_NotFound(){
        boolean deleted = series.deleteSeries("S122");
        assertFalse(deleted, "Series with Series ID S122 was not found");
    }
    @Test
    public void testSeriesAgeRegistration_Valid(){
        assertTrue(series.isValidAge("10"));
        assertTrue(series.isValidAge("18"));
        assertTrue(series.isValidAge("3"));
    }
    @Test
    public void testSeriesAgeRegistration_InValid(){
        assertFalse(series.isValidAge("1"));
        assertFalse(series.isValidAge("19"));
        assertFalse(series.isValidAge(""));
        assertFalse(series.isValidAge("Ten"));
    }
}
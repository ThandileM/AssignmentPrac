package org.example;

import java.util.Scanner;


public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static Series series = new Series();

    public static void main(String[] args) {

        System.out.println("LATEST SERIES - 2025");
        System.out.println("***************************************");
        System.out.println("Enter (1) to launch menu or any other key to exit: ");
        String choice = scanner.nextLine();

        if (!choice.equals("1")) {
            System.out.println("Exiting Application!");
            return;
        }


        while (true) {
            showMenu();
            choice = scanner.nextLine();

            //Choice list
            switch (choice) {
                case "1":
                    captureNewSeries();
                    break;
                case "2":
                    searchSeries();
                    break;
                case "3":
                    updateSeries();
                    break;
                case "4":
                    deleteSeries();
                    break;
                case "5":
                    printReport();
                    break;
                case "6":
                    System.out.println("Exiting application! ");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");

            }
        }
    }


    private static void showMenu() {
        System.out.println("\nPlease select one of the following menu items: ");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series. ");
        System.out.println("(3) Update series. ");
        System.out.println("(4) Delete a series. ");
        System.out.println("(5) Print series report - 2025");
        System.out.println("(6) Exit Application. ");
    }


    //Capture new series
    public static void captureNewSeries() {

        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("*******************************");

        System.out.print("Enter Series ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter series name: ");
        String name = scanner.nextLine();

        String age;
        while (true) {
            System.out.print("Enter Age Restriction (2 - 18): ");
            age = scanner.nextLine();

            if (!age.matches("\\d+")) {
                System.out.println("You have entered a incorrect series age!!! please re-enter the series age>> ");
                continue;
            }
            int ageValue = Integer.parseInt(age);

            if (ageValue < 2 || ageValue > 18) {
                System.out.println("You have entered a incorrect series age!!! please re-enter the series age>>");
            } else {
                break;
            }
        }

        System.out.print("Enter Number of Episodes: ");
        String episode = scanner.nextLine();

        series.addSeries(new SeriesModel(id, name, age, episode));
        System.out.println("Series processed successfully!!!");
        System.out.print("Enter (1) to launch menu or any  other key to exit: ");
        String choice = scanner.nextLine();
        if (!choice.equals("1")) {
            System.out.println("Exiting application");
            System.exit(0);
        }
    }

    //Search for a series
    public static void searchSeries() {
        System.out.print("Enter the Series ID to search: ");
        String Id = scanner.nextLine();
        SeriesModel found = series.searchSeries(Id);


        if (found != null) {
            System.out.println("----------------------------------------------------------");
            System.out.println("SERIES ID: " + found.getSeriesId());
            System.out.println("SERIES NAME: " + found.getSeriesName());
            System.out.println("SERIES AGE RESTRICTION: " + found.getSeriesAge());
            System.out.println("SERIES NUMBER OF EPISODES: " + found.getSeriesName() + ":" + found.getSeriesNumberOfEpisode());
            System.out.println("----------------------------------------------------------");
        } else {
            System.out.println("Series with series Id: " + Id + " was not found.");
            System.out.println("----------------------------------------------------------");
        }
        System.out.print("Enter (1) to launch menu or any  other key to exit: ");
        String choice = scanner.nextLine();
        if (!choice.equals("1")) {
            System.out.println("Exiting application");
            System.exit(0);
        }
    }


    //Update age restriction
    public static void updateSeries() {
        System.out.print("Enter the series ID to update: ");
        String Id = scanner.nextLine();

        SeriesModel existing = series.searchSeries(Id);
        if (existing == null) {
            System.out.println("Series with Series ID: " + Id + " was not found");
            return;
        }
        System.out.print("Enter the series name: ");
        String newName = scanner.nextLine();

        String newAge;
        while (true) {
            System.out.print("Enter the age restrictions(2 - 18): ");
            newAge = scanner.nextLine();
            if (series.isValidAge(newAge)) break;
            System.out.println("You have entered a incorrect series age!!! please re-enter the series age>> ");
        }
        System.out.println("Enter the number of Episodes: ");
        String newEpisodes = scanner.nextLine();

        if (series.updateSeries(Id, newName, newAge, newEpisodes)) {
            System.out.println("Series updated successfully!");
        }

    }


    //Delete a series
    public static void deleteSeries() {
        System.out.println("Enter series ID to delete: ");
        String Id = scanner.nextLine();

        SeriesModel existing = series.searchSeries(Id);
        if (existing == null) {
            System.out.println("Series with ID: " + Id + " was not found");
            return;
        }
        System.out.println("Are you sure you want to delete series " + Id + " from the system? Yes (y) to delete. ");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (confirm.equals("y")) {
            if (series.deleteSeries(Id)) {
                System.out.println("------------------------------------------------------------");
                System.out.println("Series with Series Id: " + Id + " WAS deleted!");
                System.out.println("------------------------------------------------------------");
            } else {
                System.out.println("Series not found.");

            }
        }
    }
        //Print series report
        public static void printReport () {
            System.out.println("TV Series Report - 2025");
            if (Series.seriesList.isEmpty()) {
                System.out.println("No series captured yet.");
            } else {
                for (SeriesModel s : Series.seriesList) {
                    System.out.println("-------------------------------------------------------");
                    System.out.println("SERIES ID: " + s.SeriesId);
                    System.out.println("SERIES NAME: " + s.SeriesName);
                    System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
                    System.out.println("SERIES EPISODE: " + s.SeriesNumberOfEpisode);
                    System.out.println("-------------------------------------------------------");
                }
            }
        }
    }



package com.ft.avaj;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import com.ft.avaj.towers.WeatherTower;
import com.ft.avaj.utils.Parser; 

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Please provide a valid file path");
            return;
        }

        String filePath = args[0];
        File inputFile = new File(filePath);
        
        try (Scanner scanner = new Scanner(inputFile)) {
            int runTimes = Integer.parseInt(scanner.nextLine());
            
            if (runTimes <= 0) {
                System.err.println("Invalid run times in file.");
                return;
            }
            
            String filename = "simulation.txt";
            OutputStream outputFile = new FileOutputStream(filename);
            PrintStream fileOut = new PrintStream(outputFile);
            System.setOut(fileOut);

            WeatherTower tower = new WeatherTower();
            Parser parser = new Parser();

            while (scanner.hasNextLine()) {
                String data = scanner.nextLine();
                parser.parse(data, tower);
              
            }

            for (int i = 0; i < runTimes; ++i) {
                tower.changeWeather();
            }
            fileOut.close();

        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error parsing the number of simulation runs or aircraft data: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }
}
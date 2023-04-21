/* *****************************************
 * CSCI205 -Software Engineering and Design
 * Spring 2023
 * Instructor: Prof. Brian King
 *
 * Name: Joshua Lee
 * Section: Section 1 9 am
 * Date: 4/5/23
 * Time: 9:57 AM
 *
 * Project: csci205_final_project
 * Package: org.mental_health
 * Class: AppController
 *
 * Description:
 *
 * ****************************************
 */

package org.mental_health;

import javafx.geometry.Pos;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;

import java.io.*;
import java.lang.reflect.Array;
import java.sql.Time;
import java.time.LocalDate;
import java.util.*;

public class AppController {
    private AppModel theModel;
    private AppView theView;
    private boolean isClicked = false;
    private double progress = 0;
    private double regress = 0.2;
    private int progresslbl = 0;
    private PrintWriter moodFile;
    private ArrayList<String> moodHolder;
    private HashMap<String,String> uniqueDates;
    private Map<LocalDate, String> uniqueTree;

    /**
     * create a new AppController that will instantiate the model and the view
     * @param theModel
     * @param theView
     */
    public AppController(AppModel theModel, AppView theView) throws IOException{
        this.theModel = theModel;
        this.theView = theView;
        this.moodHolder = new ArrayList<>();

        // create a new tree with a comparator
        uniqueTree = new TreeMap<>(new Comparator<LocalDate>() {
            @Override
            public int compare(LocalDate date1, LocalDate date2) {
                return date1.compareTo(date2);
            }
        });

        initEventHandlers();
        sceneChangeHandler();
    }

    /**
     * handle the event handlers
     */
    private void initEventHandlers() throws IOException {

        for (Button button : theView.getButtonList()) {
            String originalStyle = button.getStyle();
            button.setOnAction(event -> {
                theModel.Update_Day_Mood(button.getId());// Add Day Mood to the HashMap

                this.uniqueTree.put(theModel.getDate(), button.getId()); // add the date and id to the tree

                for (Button removebutton : theView.getButtonList()) { // changes color of button
                    removebutton.setStyle(originalStyle);
                }
                // call the method to write to the file
                saveDataToFile();
                button.setStyle("-fx-background-color: green;");
            });
        }

        // method will edit the habit progress bar
        for (RadioButton habitButtons : theView.getHabitButtons()) {
            habitButtons.setOnAction(event -> {
                if (habitButtons.isSelected()) {
                    progress += 0.2;
                    progresslbl += 1;
                } else if (!habitButtons.isSelected()) {
                    progress -= 0.2;
                    progresslbl -= 1;
                }
                theView.getHabitProgress().setProgress(progress);
                theView.getProgresslbl().setText(progresslbl + "/5");
                if (progresslbl == 5){
                    theView.getProgresslbl().setText("FINISHED!");
                }
            });
        }



        // add the data from the file to the graph
        // Mood Scores are Assigned on a 0-4 Scale
        // 0-Very Bad, 1-Poor, 2-Medium, 3-Good, 4-Excellent
        XYChart.Series<String, Number> data = new XYChart.Series<>();

        File file = new File("moodFile.txt");
        try {
            Scanner scnr = new Scanner(file);
            // check every line in the file
            while (scnr.hasNextLine()){
                String line = scnr.nextLine();
                // add each line to the arraylist
                moodHolder.add(line);
                // split the file strings for values to be used in the graph
                String[] parts = line.replace("{", "").replace("}","")
                        .replaceAll("^\\d{4}-","").split("=");
                // make sure the length is not lower than 1
                if (parts.length >= 2) {
                    // add the values to the graph
                    data.getData().add(new XYChart.Data<>(parts[0], Integer.parseInt(parts[1])));
                }
            }
        }
        catch (FileNotFoundException e){
            e.getMessage();
        }
        // Set the data to the bar chart
        theView.getBarChart().getData().add(data);
    }

    private void sceneChangeHandler() {
        theView.getChatBotButton().setOnAction(event -> {
            // add the home scene to the rootScene
            theView.getRootScene().getChildren().set(0, theView.getChatBotScene());
        });

        theView.getHomeButton().setOnAction(event -> {
            theView.getRootScene().getChildren().set(0, theView.getHomeScene());
        });

        theView.getCommunityButton().setOnAction(event -> {
            theView.getRootScene().getChildren().set(0, theView.getCommunityScene());
        });

        theView.getLibraryButton().setOnAction(event -> {
            theView.getRootScene().getChildren().set(0, theView.getLibraryScene());
        });

        theView.getMeButton().setOnAction(event -> {
            theView.getRootScene().getChildren().set(0, theView.getMeScene());
        });
    }

    /**
     * this method will create a new file and override the current one
     */
    private void saveDataToFile() {
            File file = new File("moodFile.txt");
            try{
                PrintWriter writer = new PrintWriter(file);
                if (moodHolder.size() == 0)
                {
                    writer.println(uniqueTree);
                }
                else {
                    for (String uniqueDates : moodHolder) {
                        writer.println(uniqueDates);
                    }
                    writer.println(uniqueTree);
                }
                writer.close();
            }
            catch (FileNotFoundException e){
                e.getMessage();
            }
    }

    /**
     * create bindings as necessary
     */
    private void initBindings(){

    }


}

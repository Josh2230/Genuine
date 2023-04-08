/* *****************************************
 * CSCI205 -Software Engineering and Design
 * Spring 2023
 * Instructor: Prof. Brian King
 *
 * Name: Joshua Lee
 * Section: Section 1 9 am
 * Date: 4/5/23
 * Time: 6:14 PM
 *
 * Project: csci205_final_project
 * Package: org.mental_health
 * Class: AppView
 *
 * Description:
 *
 * ****************************************
 */

package org.mental_health;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.CheckBox;
import javafx.scene.control.RadioButton;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;


import java.awt.*;

/**
 * create the view for the mental health app
 */
public class AppView {
    /** store the model */
    private AppModel theModel;

    /** create a new vBox root */
    private VBox root;

    /** HBox that will store the mood faces*/
    private HBox hMoods;
    /** HBox that will store the label to ask user how they are feeling */
    private HBox hMoodsQuestionBox;
    /** label that will write how are you feeling */
    private Label moodQuestion;
    private HBox moodLabels;
    private Label lblText;
    private Label habitTrackingLabel;

    /**
     * Create the container for the checkboxes and the graph next to it.
     */
    private VBox habitTrackerScene;
    private HBox listAndPieChart;
    private VBox habitList;
    private VBox habitPieChart;
    private VBox habitLists;
    private RadioButton didExercise;
    private RadioButton slept8Hours;
    private RadioButton meditated;
    private RadioButton journaled;
    private RadioButton relaxed;


    /**
     * create a new AppView that instantiates the model
     * @param theModel
     */
    public AppView(AppModel theModel){
        this.theModel = theModel;
        initSceneGraph();
    }

    /**
     * getter method that will return the root
     * @return {@Link #root}
     */
    public VBox getRoot() {
        return root;
    }

    /**
     * scene graph that will create everything to be displayed
     */
    public void initSceneGraph(){
        this.root = new VBox();

        // Initializing moodQuestionScene
        initMoodQuestionScene();

        // Initializing habitTrackerScene
        initHabitTrackerScene();

        // add the HBox to the root
        root.getChildren().add(habitTrackerScene);
    }

    private void initHabitTrackerScene() {
        // Parent scene for the Habit Tracker Scene
        this.habitTrackerScene = new VBox();
        habitTrackerScene.getStyleClass().add("habit-tracker-scene");

        // Create the label for habit tracking
        habitTrackingLabel = new Label("Today's Habit Tracker");
        Button editButton = new Button();
        editButton.setLabel("Edit habits");

        // HBox as container for list and pie chart
        this.listAndPieChart = new HBox();

        // Two VBoxes for habit list and habit pie chart
        this.habitList = new VBox();
        this.habitPieChart = new VBox();

        //add the VBoxes to the HBox
        habitTrackerScene.getChildren().add(habitTrackingLabel);
        habitTrackerScene.getChildren().add(listAndPieChart);
        //habitTrackerScene.getChildren().add(habitPieChart);

        listAndPieChart.getChildren().add(habitList);
        listAndPieChart.getChildren().add(habitPieChart);

        this.didExercise = new RadioButton("Exercise");
        this.slept8Hours = new RadioButton("8 hours sleep");
        this.meditated = new RadioButton("Meditation");
        this.journaled = new RadioButton("Journaling");
        this.relaxed = new RadioButton("Relaxed");

        //add the buttons to habitList
        this.habitList.getChildren().addAll(didExercise, slept8Hours, meditated, journaled, relaxed);

        Circle pieChartMock = new Circle(40);
        pieChartMock.setFill(Color.WHITE);
        pieChartMock.setStroke(Color.GREEN);
        pieChartMock.setStrokeWidth(15);
        // add each circle to the HBox for moods
        habitPieChart.getChildren().add(pieChartMock);

    }

    private void initMoodQuestionScene() {
        // instantiate the HBoxes for the moods and the text
        hMoods = new HBox();
        hMoodsQuestionBox = new HBox();
        moodLabels = new HBox();

        // create the question label
        moodQuestion = new Label("How are you feeling today?");

        // add the label and HBoxes to the CSS file
        moodQuestion.getStyleClass().add("hmoods-question");
        hMoodsQuestionBox.getStyleClass().add("hmoods-question-box");
        moodLabels.getStyleClass().add("hmoods-labels-hbox");
        hMoods.getStyleClass().add("hmoods-box");

        // add the Hbox label and Hbox moods to the root
        this.root.getChildren().add(hMoodsQuestionBox);
        this.root.getChildren().add(hMoods);
        this.root.getChildren().add(moodLabels);

        // add the label to the Hbox for the label
        hMoodsQuestionBox.getChildren().add(moodQuestion);

        // create mood labels
        String[] moods = {"Very bad", "Poor", "Medium", "Good", "Excellent"};
        for (int i = 0; i < moods.length; i++) {
            lblText = new Label(moods[i]);
            lblText.setTextFill(Color.WHITE);
            moodLabels.getChildren().add(lblText);
        }


        // create 5 circles each for the mood, and set the color
        for (int i = 0; i < 5; i++) {
            Circle circleMood = new Circle(35);
            circleMood.setFill(Color.GREEN);
            circleMood.setStroke(Color.WHITE);
            circleMood.setStrokeWidth(2);
            // add each circle to the HBox for moods
            hMoods.getChildren().add(circleMood);
        }
    }

    /**
     * InitStyling Method (may or may not be used)
     */
    private void initStyling() {

    }

}

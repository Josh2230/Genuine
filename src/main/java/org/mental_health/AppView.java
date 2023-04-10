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
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;


import java.awt.*;
import java.io.File;
import java.util.ArrayList;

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
    private Label moodQuestionLabel;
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
    private VBox moodQuestionScene;
    private ArrayList<Button> buttonsArray;
    private ProgressBar habitProgress;
    private ArrayList<RadioButton> habitButtons;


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

        // add the mood question scene to the root
        root.getChildren().add(moodQuestionScene);

        // add the HBox to the root
        root.getChildren().add(habitTrackerScene);
    }

    private void initHabitTrackerScene() {
        // Parent scene for the Habit Tracker Scene
        this.habitTrackerScene = new VBox();

        habitTrackerScene.getStyleClass().add("habit-tracker-scene");

        HBox habitTrackerTitleBox = new HBox();
        habitTrackerScene.getStyleClass().add("habit-tracker-title");

        // Create the label for habit tracking
        habitTrackingLabel = new Label("Today's Habit Tracker");
        habitTrackingLabel.getStyleClass().add("habit-tracker-label");

        Button editButton = new Button();

        // add the label to the Hbox for the label
        habitTrackerTitleBox.getChildren().add(habitTrackingLabel);

        // HBox as container for list and pie chart
        this.listAndPieChart = new HBox();

        // Two VBoxes for habit list and habit pie chart
        this.habitList = new VBox();
        this.habitPieChart = new VBox();

        //add the VBoxes to the HBox
        habitTrackerScene.getChildren().add(habitTrackerTitleBox);
        habitTrackerScene.getChildren().add(listAndPieChart);
        //habitTrackerScene.getChildren().add(habitPieChart);

        listAndPieChart.getChildren().add(habitList);
        listAndPieChart.getChildren().add(habitPieChart);

        this.didExercise = new RadioButton("Exercise");
        this.slept8Hours = new RadioButton("8 hours sleep");
        this.meditated = new RadioButton("Meditation");
        this.journaled = new RadioButton("Journaling");
        this.relaxed = new RadioButton("Relaxed");

        habitButtons = new ArrayList<>();
        habitButtons.add(this.didExercise);
        habitButtons.add(this.slept8Hours);
        habitButtons.add(this.meditated);
        habitButtons.add(this.journaled);
        habitButtons.add(this.relaxed);

        //add the buttons to habitList
        this.habitList.getChildren().addAll(didExercise, slept8Hours, meditated, journaled, relaxed);

//        Circle pieChartMock = new Circle(40);
//        pieChartMock.setFill(Color.WHITE);
//        pieChartMock.setStroke(Color.GRAY);
//        pieChartMock.setStrokeWidth(15);
//        // add each circle to the HBox for moods
//        habitPieChart.getChildren().add(pieChartMock);

        habitProgress = new ProgressBar(0);
        habitPieChart.getChildren().add(habitProgress);

    }

    private void initMoodQuestionScene() {
        moodQuestionScene = new VBox();
        moodQuestionScene.getStyleClass().add("mood-question-scene");

        // instantiate the HBoxes for the moods and the text
        hMoods = new HBox();
        hMoodsQuestionBox = new HBox();
        moodLabels = new HBox();

        // create the question label
        moodQuestionLabel = new Label("How are you feeling today?");

        // add the label and HBoxes to the CSS file
        moodQuestionLabel.getStyleClass().add("hmoods-question");
        hMoodsQuestionBox.getStyleClass().add("hmoods-question-box");
        moodLabels.getStyleClass().add("hmoods-labels-hbox");
        hMoods.getStyleClass().add("hmoods-box");

        // add the Hbox label and Hbox moods to the root
        this.moodQuestionScene.getChildren().add(hMoodsQuestionBox);
        this.moodQuestionScene.getChildren().add(hMoods);
        this.moodQuestionScene.getChildren().add(moodLabels);

        // add the label to the Hbox for the label
        hMoodsQuestionBox.getChildren().add(moodQuestionLabel);


        /*
        Button poor = new Button("poor");
        Button medium = new Button("Medium");
        Button good = new Button("Good");
        Button excellent = new Button("Excellent");

        hMoods.getChildren().add(veryPoor);*/


        // create mood labels
        /*String[] moods = {"Very bad", "Poor", "Medium", "Good", "Excellent"};
        for (int i = 0; i < moods.length; i++) {
            lblText = new Label(moods[i]);
            lblText.setTextFill(Color.WHITE);
            moodLabels.getChildren().add(lblText);
        }*/

        // Loading images
        Image veryBadImg = new Image("/final_project/veryBad.png");
        Image poorImg = new Image("/final_project/poor.png");
        Image mediumImg = new Image("/final_project/medium.png");
        Image goodImg = new Image("/final_project/good.png");
        Image excellentImg = new Image("/final_project/excellent.png");

        // Displaying images
        ImageView veryBadView = new ImageView(veryBadImg);
        ImageView poorView = new ImageView(poorImg);
        ImageView mediumView = new ImageView(mediumImg);
        ImageView goodView = new ImageView(goodImg);
        ImageView excellentView = new ImageView(excellentImg);


        veryBadView.setFitHeight(80);
        poorView.setFitHeight(80);
        mediumView.setFitHeight(80);
        goodView.setFitHeight(80);
        excellentView.setFitHeight(80);

        veryBadView.setPreserveRatio(true);
        poorView.setPreserveRatio(true);
        mediumView.setPreserveRatio(true);
        goodView.setPreserveRatio(true);
        excellentView.setPreserveRatio(true);

        // Setting up a button
        Button veryBad = new Button();
        Button poor = new Button();
        Button medium = new Button();
        Button good = new Button();
        Button excellent = new Button();

        buttonsArray = new ArrayList<>();
        buttonsArray.add(veryBad);
        buttonsArray.add(poor);
        buttonsArray.add(medium);
        buttonsArray.add(good);
        buttonsArray.add(excellent);

        // Setting the location of the button
        //veryBad.setTranslateX(10);
        //veryBad.setTranslateY(25);
        //Setting the size of the button
        veryBad.setPrefSize(56.8, 74);
        poor.setPrefSize(56.8, 74);
        medium.setPrefSize(56.8, 74);
        good.setPrefSize(56.8, 74);
        excellent.setPrefSize(56.8, 74);

        // Setting the graphic to the button
        veryBad.setGraphic(veryBadView);
        poor.setGraphic(poorView);
        medium.setGraphic(mediumView);
        good.setGraphic(goodView);
        excellent.setGraphic(excellentView);

        //create toggle group for the buttons


        hMoods.getChildren().addAll(veryBad, poor, medium, good, excellent);

        //Creating a graphic (image)
        /*Image img = new Image("final_project/veryBad.svg");
        ImageView view = new ImageView(img);
        view.setFitHeight(80);
        view.setPreserveRatio(true);*/
        // Creating mood buttons

        //Setting the location of the button
        /*veryPoor.setTranslateX(200);
        veryPoor.setTranslateY(25);
        //Setting the size of the button
        veryPoor.setPrefSize(80, 80);
        //Setting a graphic to the button
        veryPoor.setGraphic(view);*/

        // create 5 circles each for the mood, and set the color
        /*for (int i = 0; i < 5; i++) {
            Circle circleMood = new Circle(35);
            circleMood.setFill(Color.GREEN);
            circleMood.setStroke(Color.WHITE);
            circleMood.setStrokeWidth(2);
            // add each circle to the HBox for moods
            hMoods.getChildren().add(circleMood);
        }*/
    }

    /**
     * InitStyling Method (may or may not be used)
     */
    private void initStyling() {

    }

    public ArrayList<Button> getButtonList(){
        return buttonsArray;
    }

    public ProgressBar getHabitProgress(){
        return habitProgress;
    }

    public ArrayList<RadioButton> getHabitButtons(){
        return habitButtons;
    }

}

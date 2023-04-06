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

}

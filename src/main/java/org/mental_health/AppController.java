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

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import org.mental_health.AppModel;
import org.mental_health.AppView;

import java.util.Optional;

public class AppController {
    private AppModel theModel;
    private AppView theView;
    private boolean isClicked = false;
    private double progress = 0;
    private double regress = 0.2;
    private int progresslbl = 0;

    /**
     * create a new AppController that will instantiate the model and the view
     * @param theModel
     * @param theView
     */
    public AppController(AppModel theModel, AppView theView){
        this.theModel = theModel;
        this.theView = theView;
        initEventHandlers();
    }

    /**
     * handle the event handlers
     */
    private void initEventHandlers(){
        for (Button button : theView.getButtonList()) {
            String originalStyle = button.getStyle();
            button.setOnAction(event -> {
//            if (isClicked) {
                System.out.println(button.getId());
                theModel.Update_Day_Mood(button.getId());// Add Day Mood to the HashMap
                System.out.println(theModel.map);
//                button.setStyle(originalStyle);
//                isClicked = false;

//            } else {
                for (Button removebutton : theView.getButtonList()) {
                    removebutton.setStyle(originalStyle);
//                    isClicked = false;
                }
                button.setStyle("-fx-background-color: green;");
//                isClicked = true;
//            }
            });
        }

        for (RadioButton habitButtons : theView.getHabitButtons()){
            habitButtons.setOnAction(event -> {
                if (habitButtons.isSelected()){
                    progress +=0.2;
                    progresslbl += 1;
                }

                else if (!habitButtons.isSelected()){
                    progress -= 0.2;
                    progresslbl -= 1;
                }
                theView.getHabitProgress().setProgress(progress);
                theView.getProgresslbl().setText(progresslbl + "/5");
            });
        }


//        theView.getEditButton().setOnAction(event -> {
//            TextInputDialog dialog = new TextInputDialog("");
//            dialog.setTitle("Edit Radio Button Text");
//            dialog.setHeaderText("Enter new text for radio buttons:");
//
//
//            for (RadioButton habitButtons : theView.getHabitButtons()) {
////                habitButtons.setOnMouseClicked(event1 -> {
//                    Optional<String> result = dialog.showAndWait();
//                    if (result.isPresent()){
//                        result.ifPresent(newText -> {
//                            habitButtons.setText(newText);
//                        });
//
//                }
//                else {
//                    break;
//                }
////                });
//            }
//        });
    }

    /**
     * create bindings as necessary
     */
    private void initBindings(){

    }


}

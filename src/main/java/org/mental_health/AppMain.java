/* *****************************************
 * CSCI205 - Software Engineering and Design
 * Spring 2023
 *
 * Author: Prof. King
 *
 * Name: Alexander Pisarchik Shketav
 * Date: 04/05/2023
 * Time: 9:30 AM

 * Project: csci205_final_project
 * Class: AppMain
 *
 * Description:
 * Main class for the metnal health app
 * ****************************************
 */

package org.mental_health;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * The main class that initializes all classes for our app
 */
public class AppMain extends Application {

    /**
     * private fields containing the required MVC components
     */
    private AppModel theModel;
    private AppView theView;
    private AppController theController;

    /**
     * The applications initialization method. Method is called immediately
     * after the application class is loaded and constructed, but before the
     * start() method is invoked
     */
    @Override
    public void init() throws Exception {
        super.init();
        this.theModel = new AppModel();
        this.theView = new AppView(theModel);
        this.theController = new AppController(theModel, theView);
    }

    /**
     * The main entry point for all JavaFX applications.
     * The start method is called after the init method has returned,
     * and after the system is ready for the application to begin running.
     *
     * <p>
     * NOTE: This method is called on the JavaFX Application Thread.
     * </p>
     */
    @Override
    public void start(Stage primaryStage) {
        Scene scene = new Scene(this.theView.getHomeScene());

        scene.getStylesheets().add(
                getClass().getResource("/final_project/final_project.css")
                        .toExternalForm());

        primaryStage.setTitle("Genuine - Mental Health App for Students");
        primaryStage.setScene(scene);
        primaryStage.sizeToScene();
        primaryStage.show();
    }

    /**
     * Standard main program for a JavaFX application
     *
     * @param args
     */
    public static void main(String[] args) {
        launch(args);
    }
}
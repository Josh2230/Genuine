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

import org.mental_health.AppModel;
import org.mental_health.AppView;

public class AppController {
    private AppModel theModel;
    private AppView theView;

    /**
     * create a new AppController that will instantiate the model and the view
     * @param theModel
     * @param theView
     */
    public AppController(AppModel theModel, AppView theView){
        this.theModel = theModel;
        this.theView = theView;
    }

    /**
     * handle the event handlers
     */
    private void initEventHandlers(){

    }

    /**
     * create bindings as necessary
     */
    private void initBindings(){

    }

    /**
     * handle the event handlers to the actual action
     */
    private void handleActionEvents(){

    }

}

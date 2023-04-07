/* *****************************************
 * CSCI205 -Software Engineering and Design
 * Spring 2023
 * Instructor: Prof. Brian King
 *
 * Name: Joshua Lee
 * Section: Section 1 9 am
 * Date: 4/5/23
 * Time: 9:36 AM
 *
 * Project: csci205_final_project
 * Package: org.mental_health
 * Class: MentalHealthModel
 *
 * Description:
 *
 * ****************************************
 */

package org.mental_health;

import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;

public class AppModel {
    /** simple boolean to check if box is checked */
    private SimpleBooleanProperty isChecked;
    /** simple boolean to check if box is unchecked */
    private SimpleBooleanProperty isUnchecked;

    /**
     * create a new app model
     */
    public AppModel(){
        this.isChecked = new SimpleBooleanProperty(true);
        this.isUnchecked = new SimpleBooleanProperty(false);

    }

    /**
     * getter method for isChecked boolean
     * @return
     */
    public boolean isIsChecked() {
        return isChecked.get();
    }

    /**
     * getter method that returns the isChecked object
     * @return {@link #isChecked}
     */
    public SimpleBooleanProperty isCheckedProperty() {
        return isChecked;
    }

    /**
     * getter method for isUnchecked boolean
     * @return
     */
    public boolean isIsUnchecked() {
        return isUnchecked.get();
    }

    /**
     * getter method that returns the isUnchecked object
     * @return {@link #isUnchecked}
     */
    public SimpleBooleanProperty isUncheckedProperty() {
        return isUnchecked;
    }
}

// Testing
# CSCI 205 - Software Engineering and Design
Bucknell University
Lewisburg, PA
 
### Course Info
Instructor: Brian King
Semester: Spring semester

## Team Information

#### Team Name:

Genuine

#### Team Memebers & Roles:
Joshua Lee - Scrum Master

Alexander Pisarchik Shketav - Developer

Yuki Yao - Product Owner

Ahmad Rehman - Developer

#### Team Memeber Info:
Joshua Lee is a first year computer science major.

Alexander PS is a sophmore physics and computer science double major

Yuki Yao is a sophmore computer science major

Ahmad is a junior computer engineering major

## Project Summary 
//TODO

The project is a mental health app. It is meant to allow users to track 
their overall mental well-being as well as taking quick note of healthy 
daily activities that they have done.

## Package Structure

The project is structured using the MVC design pattern pattern.
MVC stands for "Model, View, Design"
The View represents what the user sees. This class builds the GUI 
and helps stylize it (ie alight things to the center or place 
things in a certain order)
The Model represents the logic of the program. This is where user input 
is processed and results are returned. Data is recorded through this class 
as well.
The Controller is what links the view to the model (ie the GUI to the logic). 
This class is what takes the input from what is happening in the GUI, such as
clicked buttons and typed in input, and sends it to the model to be processed.
It also binds different events such as button clicks to separate events in
the GUI, such as clicking a button in order to go to a different page/part of 
the app.
The Main method is small compared to the other classes but is what brings 
them all together. It is the JavaFX application class unlike the others 
which are basic Java classes. It contains instances of each of the 
previous three classes and is what binds them to each other and actually
initializes the GUI.
Other than these four most important classes, the resources folder contains 
images and text files that the program uses build the GUI.

## 3rd Party Libraries

JavaFX --- Version 17 --- https://openjfx.io/

## Video Presentation URL
//TODO
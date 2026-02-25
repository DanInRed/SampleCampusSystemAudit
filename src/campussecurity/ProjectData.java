/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campussecurity;

/**
 *
 * @author Dash
 */
public class ProjectData {
    private String projectName;
    private double estimatedCost;
    private double actualSpent;
    private char category;
    
    public ProjectData(String projectName, double estimatedCost, double actualSpent, char category){
        this.projectName = projectName;
        this.estimatedCost = estimatedCost;
        this.actualSpent = actualSpent;
        this.category = category;
    }
    
    public String getProjectName(){
        return this.projectName;
    }
    public double getEstimatedCost(){
        return this.estimatedCost;
    }
    public double getActualSpent(){
        return this.actualSpent;
    }
    public char getCategory(){
        return this.category;
    }
}

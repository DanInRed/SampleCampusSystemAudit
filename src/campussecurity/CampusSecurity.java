package campussecurity;

/**
 *
 * @author Dash
 */

//check if local file is updated

//import java.util.Scanner;
//import java.util.ArrayList;
public class CampusSecurity {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Main has used InputValidator.java to Decouple the inputs
        FacilityProject projectManage = new FacilityProjectManager();
        
        System.out.println("Welcome to Campus Security Website!");
        System.out.println("\nGoodbye to MANUAL PAPERWORKS You're welcome Registrar!");
        System.out.println("Dont forget to treat us with coffee and (optional) respect\n");
        
    
        int size = InputValidator.getValidInt("Number of Projects: ");
        int count = 0;
        while(count < size){
            System.out.println("Project #" + (count+1));
            String name = InputValidator.getValidString("Project Name: ");
            double estimate = InputValidator.getValidDouble("Projects' Estimate Cost (Approved Budget): ");
            double actual = InputValidator.getValidDouble("Projects' Actual Cost: ");
            char category = InputValidator.getValidChar("Project Type('S' for Safety, 'I' for Infrastructure, 'L' for Labs.): ");
            projectManage.addData(name, estimate, actual, category);
            count++;
        }
        System.out.println("\n");
        projectManage.analyzeProject();
        
        //this will close the global scanner of InputValidator.java
        InputValidator.closeScanner();
    }
    
}

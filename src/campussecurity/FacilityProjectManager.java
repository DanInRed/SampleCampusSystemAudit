package campussecurity;

import java.util.ArrayList;
import java.text.DecimalFormat;
/**
 *
 * @author Dash
 */
public class FacilityProjectManager implements FacilityProject{
    private ArrayList<ProjectData> projects;
    private DecimalFormat df = new DecimalFormat("#,##0.00");
    private DecimalFormat percent = new DecimalFormat("0.00%");
    
    public FacilityProjectManager(){
        this.projects = new ArrayList<>();
    }
    @Override
    public void addData(String projectName, double estimatedCost, double actualSpent, char category){
        this.projects.add(new ProjectData(projectName, estimatedCost, actualSpent, category));
    }
    
    @Override
    public void analyzeProject() {
        int count = 1;
        
        if(projects.isEmpty()){
            System.out.println("No projects found to analyze.");
            return;
        }
        
        for(ProjectData p: projects){
            if(p.getEstimatedCost() == 0){
                System.out.println("Project #" + count + " has zero as denominator (estimated Cost)");
                continue; // skip to the next 
            }
            double variance = p.getActualSpent() - p.getEstimatedCost();
            double percentIncrease = (variance / p.getEstimatedCost()) * 100.0;

            System.out.println("--- Audit Report ---");
            System.out.println("Project Name: " + p.getProjectName());
            
            
            // Category Logic modern switch in a string
            String categoryLabel = switch (p.getCategory()) {
                case 'S' -> "Safety";
                case 'I' -> "Infrastructure";
                case 'L' -> "Laboratory";
                default  -> "Unknown";
            };
            
            System.out.println("Category: " + categoryLabel);
            System.out.println("Budget Variance: " + df.format(variance));
            System.out.println("Percentage of Excess Amount: " + percent.format(percentIncrease/100.0));
            // The "Campus Guard" Logic
            if (percentIncrease > 15.0) {
                System.out.println("STATUS: [!] FLAG FOR FINANCIAL INVESTIGATION");
                System.out.println("REASON: Variance exceeds 15% campus safety threshold.");
            } else if (variance < 0) {
                System.out.println("STATUS: [✓] UNDER BUDGET - High Efficiency");
            } else {
                System.out.println("STATUS: [✓] APPROVED - Within acceptable range.");
            }
            count++;
        }
    }
    
    
}

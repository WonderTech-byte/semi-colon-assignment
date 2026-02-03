package assignments.otherassignments;

import java.util.Scanner;
public class BmiCalculator{
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter your Weights in Pounds(lbs): ");
        double weight = input.nextDouble();

        System.out.print("Enter your Height in Inches: ");
        double height = input.nextDouble();

        double bmi = (weight * 703)/(height * height);

        if(bmi < 18.5){
            System.out.println("YOUR BMI CATEGORIES: " + bmi);
            System.out.println(" ________________________________________________");  
            System.out.println("BMI CATEGORIES ");  
            System.out.println(" ________________________________________________");  
            System.out.println("Below 18.5      Underweight"); 
            System.out.println("18.5 - 24.9     Healthy Weight"); 
            System.out.println("25.0 - 29.9     Overweight"); 
            System.out.println("30.0 - 34.9     Obesity Class I (Moderate)"); 
            System.out.println("35.0 - 39.9     Obesity Class II (Severe)"); 
            System.out.println("18.5 - 24.9     Obesity Class III (Very Severe)"); 
             System.out.println(" ________________________________________________");  
        }
        
        if(bmi >= 18.5 && bmi <= 24.9){
            System.out.println("YOUR BMI CATEGORIES: " + bmi);
            System.out.println(" ________________________________________________");  
            System.out.println("BMI CATEGORIES ");  
            System.out.println(" ________________________________________________");  
            System.out.println("Below 18.5      Underweight"); 
            System.out.println("18.5 - 24.9     Healthy Weight"); 
            System.out.println("25.0 - 29.9     Overweight"); 
            System.out.println("30.0 - 34.9     Obesity Class I (Moderate)"); 
            System.out.println("35.0 - 39.9     Obesity Class II (Severe)"); 
            System.out.println("18.5 - 24.9     Obesity Class III (Very Severe)"); 
             System.out.println(" ________________________________________________");  
        }
        if(bmi >= 25.0 && bmi <= 29.9){
            System.out.println("YOUR BMI CATEGORIES: " + bmi);
            System.out.println(" ________________________________________________");  
            System.out.println("BMI CATEGORIES ");  
            System.out.println(" ________________________________________________");  
            System.out.println("Below 18.5      Underweight"); 
            System.out.println("18.5 - 24.9     Healthy Weight"); 
            System.out.println("25.0 - 29.9     Overweight"); 
            System.out.println("30.0 - 34.9     Obesity Class I (Moderate)"); 
            System.out.println("35.0 - 39.9     Obesity Class II (Severe)"); 
            System.out.println("18.5 - 24.9     Obesity Class III (Very Severe)"); 
             System.out.println(" ________________________________________________");  
        }
        if(bmi >= 30.0 && bmi <= 34.9){
            System.out.println("YOUR BMI CATEGORIES: " + bmi);
            System.out.println(" ________________________________________________");  
            System.out.println("BMI CATEGORIES ");  
            System.out.println(" ________________________________________________");  
            System.out.println("Below 18.5      Underweight"); 
            System.out.println("18.5 - 24.9     Healthy Weight"); 
            System.out.println("25.0 - 29.9     Overweight"); 
            System.out.println("30.0 - 34.9     Obesity Class I (Moderate)"); 
            System.out.println("35.0 - 39.9     Obesity Class II (Severe)"); 
            System.out.println("18.5 - 24.9     Obesity Class III (Very Severe)"); 
             System.out.println(" ________________________________________________");  
        }
        if(bmi >= 35.0 && bmi <= 39.9){
           System.out.println("YOUR BMI CATEGORIES: " + bmi);
            System.out.println(" ________________________________________________");  
            System.out.println("BMI CATEGORIES ");  
            System.out.println(" ________________________________________________");  
            System.out.println("Below 18.5      Underweight"); 
            System.out.println("18.5 - 24.9     Healthy Weight"); 
            System.out.println("25.0 - 29.9     Overweight"); 
            System.out.println("30.0 - 34.9     Obesity Class I (Moderate)"); 
            System.out.println("35.0 - 39.9     Obesity Class II (Severe)"); 
            System.out.println("18.5 - 24.9     Obesity Class III (Very Severe)"); 
             System.out.println(" ________________________________________________");  
        }
        if(bmi >= 40){
            System.out.println("YOUR BMI CATEGORIES: " + bmi);
            System.out.println(" ________________________________________________");  
            System.out.println("BMI CATEGORIES ");  
            System.out.println(" ________________________________________________");  
            System.out.println("Below 18.5      Underweight"); 
            System.out.println("18.5 - 24.9     Healthy Weight"); 
            System.out.println("25.0 - 29.9     Overweight"); 
            System.out.println("30.0 - 34.9     Obesity Class I (Moderate)"); 
            System.out.println("35.0 - 39.9     Obesity Class II (Severe)"); 
            System.out.println("18.5 - 24.9     Obesity Class III (Very Severe)"); 
             System.out.println(" ________________________________________________");  
        }
        
    }
}

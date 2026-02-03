package others;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Comparator;

class StudenrtGrade{
    public static void main(String...arg){

        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the number of Student: ");
        int numbersOfStudent = input.nextInt();
        
        System.out.print("Enter the numbers of SUbject: ");
        int numbersOfSubject = input.nextInt();
        System.out.println("saving>>>>> \nsaved successfully");

        double[][] studentGrade = new double[numbersOfStudent][numbersOfSubject + 2];
        int total  = 0;
        double average = 0;

        for(int studentCount = 0; studentCount < numbersOfStudent; studentCount++){
            for(int subjectCount = 0; subjectCount < numbersOfSubject; subjectCount++){
                System.out.println("Entering score for Student " + (studentCount + 1));
                System.out.print("Enter score for Subject " + (subjectCount + 1) + ": ");

                int score = input.nextInt();
                    if(score > 100 || score < 0){
                        System.out.print("Invalid Score, Enter again: ");
                        score  =  input.nextInt();
                    }
                studentGrade[studentCount][subjectCount] = score;
                System.out.println("saving>>>>> \nsaved successfully");

                total += score;
            }
                average = (double) total/ numbersOfSubject;
                studentGrade[studentCount][numbersOfSubject] = total;
                studentGrade[studentCount][numbersOfSubject + 1] = average;
                total = 0; 
        }

        System.out.println("======================================================================================");
        System.out.print("STUDENTS\t");
        for(int index = 0; index < numbersOfSubject; index++){
            System.out.print("SUB" + (index+1)+ "\t");
        }System.out.print("TOT\tAVE\tPOS\n");
        System.out.println("=======================================================================================");
          
        Arrays.sort(studentGrade, (firstPosition, nextPosition) -> Double.compare(nextPosition[numbersOfSubject + 1], firstPosition[numbersOfSubject + 1]));
        for(int counter = 0;  counter < numbersOfStudent; counter++){
           System.out.print("Student" + (counter + 1) + "\t");
           for(int index = 0; index < (numbersOfSubject + 2); index++){
                System.out.printf(String.format("%.1f", studentGrade[counter][index]) + "\t");
            }
          System.out.print(+(counter + 1) +"\n"); 
        } 
        System.out.println("======================================================================================");
        System.out.println("\n======================================================================================");
        System.out.println(" SCORE SUMMARY: ");
                


        double[] scoreAverages = new double[numbersOfSubject];        
        double lowestScore = 100;
        double highestScore = 0;
        int counter = 0;
        double score = 0;
        int lowestStudentIndex =0;
        int highestStudentIndex =0;
        int sumTotal = 0;
        double scoreAverage = 0;
        int passCount = 0;
        int failCount  = 0;
      
        for(int index = 0; index < numbersOfSubject; index++){
            for(counter = 0; counter < numbersOfStudent; counter++){
                
                if(studentGrade[counter][index] < lowestScore){
                    lowestScore = studentGrade[counter][index];
                    lowestStudentIndex = counter + 1;
                }
                
                if(studentGrade[counter][index] > highestScore){
                    highestScore = studentGrade[counter][index];
                    highestStudentIndex = counter + 1;
                }
                
                score = studentGrade[counter][index];
                sumTotal += studentGrade[counter][index];

                
            }  scoreAverage = (double)sumTotal/numbersOfSubject;
                scoreAverages[index] = scoreAverage;
                
           for(int count = 0; count < numbersOfStudent; count++){
            
                 if(studentGrade[count][index] >= scoreAverage){
                    
                    passCount += 1;          
                }else {
                    failCount +=1;
                }
                
            }

                
                System.out.println("======================================================================================");
                System.out.println("SUBJECT " + (index + 1) + "\n");
                System.out.println("Highest scoring student is: Student " + (highestStudentIndex) + " scoring " +  highestScore);
                System.out.println("Lowest scoring student is: Student " + (lowestStudentIndex) + " scoring " +  lowestScore);
                System.out.println("Total score is: " + sumTotal);
                System.out.println("Average score is : " + String.format("%.2f", scoreAverage));
                System.out.println("Number of passes: " + passCount);
                System.out.println("Number of fails: " + failCount);
                System.out.println("======================================================================================\n");

                lowestScore = 100;
                highestScore = 0;
                passCount = 0;
                failCount = 0;
                sumTotal= 0;
        }

       
       int[] scoreAnalysis = new int[numbersOfSubject];
       int scoreRange = 0;

       int hardestSubject = 100;
       int hardestSubjectIndex  = 0;

       lowestScore = 0;
       int lowestScoreIndex  = 0;
       

       int easiestSubject = 0;
       int easiestSubjectIndex = 0;

       int highestScoreStudent = 0;
       highestScore = 0;

       lowestScoreIndex = 0;  
       lowestScore = 0;
    
       highestScoreStudent = 0;
       highestScore = 0;
    
        for(int index = 0; index < numbersOfSubject; index++){
            for(counter= 0; counter < numbersOfStudent; counter++){
               if(studentGrade[counter][index] > scoreAverages[index]){
                    scoreRange += 1;
                }   
          }
        
            scoreAnalysis[index] = scoreRange;
            scoreRange = 0;
            if(scoreAnalysis[index] > easiestSubject){
                easiestSubject = scoreAnalysis[index];
                easiestSubjectIndex = index + 1;
            }

            if(scoreAnalysis[index] < hardestSubject){
                hardestSubject =  numbersOfStudent - easiestSubject;
                hardestSubjectIndex = index + 1;
                
            }
            
        }

        
            for(int studentCount = 0; studentCount < numbersOfStudent; studentCount++){
                
                 lowestScore = studentGrade[studentCount][1];
                if( lowestScore > studentGrade[studentCount][hardestSubject]){
                    lowestScore = studentGrade[studentCount][hardestSubject];
                    lowestScoreIndex =  studentCount + 1;
                }


                 highestScore = studentGrade[studentCount][1];
                if( highestScore < studentGrade[studentCount][hardestSubject]){
                    highestScore = studentGrade[studentCount][hardestSubject];
                    highestScoreStudent =  studentCount + 1;
                }


            }

        
    


        System.out.println("The easiest subject is Subject " +  easiestSubjectIndex + " with " +  easiestSubject + " passes" );
        System.out.println("The hardest subject is Subject " +  hardestSubjectIndex + " with " +  hardestSubject + " failures" );

        System.out.println("The overrall highest Score is scored by Student " + highestScoreStudent + " in Subject " + easiestSubjectIndex + " scoring " +highestScore );
        System.out.println("The overrall lowest Score is scored by Student " + lowestScoreIndex + " in Subject " + hardestSubjectIndex + " scoring " +lowestScore );
    
        
        


    }

}

package mrebuka.java;

import java.util.Scanner;
import java.util.Arrays;

class FireDrill{
    public static void main(String...arg){
        Scanner input = new Scanner(System.in);
        
        int[] numbers = {3,4,6,7,8,9, 1, 5,2,11};
//        System.out.println(taskSix(numbers));
        System.out.println(Arrays.toString(taskFourteen(numbers)));
//        System.out.println(Arrays.toString(numbers));


    }


    public static void taskOne(Scanner input){
        int[] scores = new int[10];
        for(int index = 0; index < scores.length; index++){
            System.out.print("Enter score "+ (index+1)+" : ");
            scores[index] = input.nextInt();
        }
    }


    public static void taskTwo(Scanner input){ 
        int[] scores = new int[10];
        for(int index = 0; index < scores.length; index++){
            System.out.print("Enter score "+ (index+1)+" : ");
            scores[index] = input.nextInt();
        }
        for(int index = 0; index < scores.length; index++){
            System.out.println(scores[index]);
        }
    
    }

     public static void taskThree(Scanner input){
        int[] scores = new int[10];
        for(int index = 0; index < scores.length; index++){
            System.out.print("Enter score "+ (index+1)+" : ");
            scores[index] = input.nextInt();
        }
        for(int index = 0; index < scores.length; index++){
            System.out.print( scores[index] + " ");
        }System.out.println();
    }


    public static int[] taskFour(int[] numbers){
        int length = 0;
        if(numbers.length % 2 == 0){ length = (numbers.length /2);}
        else{ length = (numbers.length /2) + 1;}

       int[] objectAtEvendIndex = new int[length];
       int count = 0;
        for(int index = 0; index < numbers.length; index +=2){
            objectAtEvendIndex[count++] = numbers[index];
        } return objectAtEvendIndex;
    }

    public static int[] taskFive(int[] numbers){
       int length = numbers.length /2;

       int[] objectAtOddIndex = new int[length];
       int count = 0;
        for(int index = 1; index < numbers.length; index +=2){
            objectAtOddIndex[count++] = numbers[index];
        } return objectAtOddIndex;
    }

    public static int taskSix(int[] numbers){
        int length = 0;
        if(numbers.length % 2 == 0){ length = (numbers.length /2);}
        else{ length = (numbers.length /2) + 1;}
       int sum = 0;
        for(int index = 0; index < numbers.length; index +=2){
            sum += numbers[index];
        } return sum;
    }

    public static int taskSeven(int[] numbers){
       int length = numbers.length /2;
       int sum = 0;
        for(int index = 1; index < numbers.length; index +=2){
            sum += numbers[index];
        } return sum;
    }

     public static int taskEight(int[] numbers){
        int length = 0;
        if(numbers.length % 2 == 0){ length = (numbers.length /2);}
        else{ length = (numbers.length /2) + 1;}

       int[] objectAtEvendIndex = new int[length];
       int count = 0;
        for(int index = 0; index < numbers.length; index +=2){
            objectAtEvendIndex[count++] = numbers[index];
        } 
        int smallestNumber = 0;
        for(int index = 0; index < objectAtEvendIndex.length; index++){
            if(smallestNumber > objectAtEvendIndex[index])smallestNumber = objectAtEvendIndex[index];
        }return smallestNumber;
    }


    public static int taskNine(int[] numbers){
       int length = numbers.length /2;

       int[] objectAtOddIndex = new int[length];
       int count = 0;
        for(int index = 1; index < numbers.length; index +=2){
            objectAtOddIndex[count++] = numbers[index];
        }
        int smallestNumber = 0;
        for(int index = 0; index < objectAtOddIndex.length; index++){
            if(smallestNumber > objectAtOddIndex[index])smallestNumber = objectAtOddIndex[index];
        }return smallestNumber;
    }


    public static int taskTen(int[] numbers){
        int length = 0;
        if(numbers.length % 2 == 0){ length = (numbers.length /2);}
        else{ length = (numbers.length /2) + 1;}

       int[] objectAtEvendIndex = new int[length];
       int count = 0;
        for(int index = 0; index < numbers.length; index +=2){
            objectAtEvendIndex[count++] = numbers[index];
        } 
        int largestNumber = 0;
        for(int index = 0; index < objectAtEvendIndex.length; index++){
            if(largestNumber < objectAtEvendIndex[index])largestNumber = objectAtEvendIndex[index];
        }return largestNumber;
    }

     public static int taskEleven(int[] numbers){
       int length = numbers.length /2;

       int[] objectAtOddIndex = new int[length];
       int count = 0;
        for(int index = 1; index < numbers.length; index +=2){
            objectAtOddIndex[count++] = numbers[index];
        }
        int largestNumber = 0;
        for(int index = 0; index < objectAtOddIndex.length; index++){
            if(largestNumber < objectAtOddIndex[index])largestNumber = objectAtOddIndex[index];
        }return largestNumber;
    }



    public static int[] taskTwelve(int[]numbers){
        int length = 0;
        if(numbers.length % 2 == 1){ length = (numbers.length - 1);}
        int[] newArray = new int[numbers.length];
        for(int index = 0; index < numbers.length; index+=2){
            for(int count = 1; count < numbers.length; count+=2){
                numbers[index] = numbers[index] + numbers[count];
                numbers[count] = numbers[index] - numbers[count];
                numbers[index] = numbers[index] - numbers[count];
            }
        }
    return numbers;
    }


    public static int[] taskThirteen(int[]numbers){
        int length = 0;
        if(numbers.length % 2 == 1){ length = (numbers.length - 1);}
        int[] newArray = new int[numbers.length];
        for(int index = 0; index < numbers.length; index+=2){
             for(int count = 1; count < numbers.length; count+=2){
                 if(numbers[index] % 2 != 0 || numbers[count] % 2 !=0){
                    numbers[index] = numbers[index] + numbers[count];
                    numbers[count] = numbers[index] - numbers[count];
                    numbers[index] = numbers[index] - numbers[count];
                }                  
            }
        }
    return numbers;
    }
    

    public static int[] taskFourteen(int[]numbers){
        int length = 0;
        if(numbers.length % 2 == 1){ length = (numbers.length - 1);}
        int[] newArray = new int[numbers.length];
        for(int index = 0; index < numbers.length; index+=2){
             for(int count = 1; count < numbers.length; count+=2){
                if(numbers[index] % 2 != 1 || numbers[count] % 2 !=1){
                    numbers[index] = numbers[index] + numbers[count];
                    numbers[count] = numbers[index] - numbers[count];
                    numbers[index] = numbers[index] - numbers[count];
                }   
            }
        }
    return numbers;
    }

    public static int[] taskFifteen(int[]numbers){
        int length = 0;
        if(numbers.length % 2 == 1){ length = (numbers.length - 1);}
        int[] newArray = new int[numbers.length];
        for(int index = 0; index < numbers.length; index+=2){
             for(int count = 1; count < numbers.length; count+=2){
                if(numbers[index] % 2 != 0 && numbers[index] % 2 != 0){
                    numbers[index] = numbers[index] + numbers[count];
                    numbers[count] = numbers[index] - numbers[count];
                    numbers[index] = numbers[index] - numbers[count];
                }   
            }
        }
    return numbers;
    }

    public static int[] taskSixteen(int[]numbers){
        int length = 0;
        if(numbers.length % 2 == 1){ length = (numbers.length - 1);}
        int[] newArray = new int[numbers.length];
        for(int index = 0; index < numbers.length; index+=2){
             for(int count = 1; count < numbers.length; count+=2){
                if(numbers[index] % 2 != 1 && numbers[count] % 2 !=1){
                    numbers[index] = numbers[index] + numbers[count];
                    numbers[count] = numbers[index] - numbers[count];
                    numbers[index] = numbers[index] - numbers[count];
                }   
            }
        }
    return numbers;
    }

    

    

}

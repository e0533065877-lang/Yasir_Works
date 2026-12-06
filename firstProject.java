
import java.util.Scanner;

public class firstProject {
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    String[] studentNames ={"Ahmed" ,"Ali", "Yaser" ,"Fai" ,"Fahad"};
    int[] studentGrades = {30,40,55,85,90};
    int numberOfStudents = studentNames.length;
    final int PASS_GRADES = 50; 
    int choice;
    do { System.out.println("\n======= Student mangement System=======");
        System.out.println("1. Show all students");
        System.out.println("2. Search for a student");
        System.out.println("3. Show class avarge");
        System.out.println("4. Show highest grade ");
        System.out.println("5. Exsit");
        System.out.println("=============================================");
        System.out.println("Enter your choice: ");
        choice = input.nextInt();
        input.nextLine();
        switch (choice) {
            case 1:
                System.out.println("\n============= all students ==================");
                for(int i=0; i<numberOfStudents; i++){
                    System.out.println("\n Student name :"+ studentNames[i]);
                    System.out.println("\n Student grade : :"+ studentGrades[i]);
                    if(studentGrades[i] >PASS_GRADES){
                        System.out.println("Pass");
                    } else{
                        System.out.println("Fail");
                    }
                }
                
                break;
                case 2:
                    System.out.println("\n Enter The student name: ");
                    String searchName = input.nextLine();
                    boolean found = false;
                    for(int i=0; i<numberOfStudents; i++){
                        if(studentNames[i].equalsIgnoreCase(searchName)){
                            System.out.println("\n Student has found");
                            System.out.println("Name: " + studentNames[i]);
                            System.out.println("Grade: " + studentGrades[i]);
                            if(studentGrades[i] >PASS_GRADES){
                        System.out.println("Pass");
                    } else{
                        System.out.println("Fail");
                    }
                         found = true;
                        
                        break;
                }
                       
                    } 
                    if(!found){
                        System.out.println("Student not found");
                    }
                    break;

                    case 3:
                        int totalGradds = 0;
                        for(int i=0; i < numberOfStudents; i++){
                            totalGradds+=studentGrades[i];
                            
                        } double avarge = (double)totalGradds/numberOfStudents;
                        System.out.println("\n =========== class avarge ============");
                        System.out.println("the avarge" + avarge);
                        break;
                        

                        case 4:
                            int highestGrade = studentGrades[0];
                            int highestIndex = 0;
                            for(int i = 1; i<numberOfStudents; i++){
                                if(studentGrades[i]>highestGrade){
                                    highestGrade = studentGrades[i];
                                highestIndex = i; 
                                }
                            
                            }
                            System.out.println(studentNames[highestIndex]);
                            System.out.println(highestGrade);
                            break;

                            case 5:
                                System.out.println("Thank you for using the app");
                                System.out.println("Good bye");
                                break;

                    
                

        
            default: 
            System.out.println("\n invailed choice please select from 1 to 5");


                break;
        }
        
    } while (choice!= 5);
    input.close();

    
}

}
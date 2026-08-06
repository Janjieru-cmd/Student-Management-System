import java.util.Scanner;
public class Menu {

    StudentManagement management = new StudentManagement();

    public void displayMenu(){
        Scanner input = new Scanner(System.in);

        System.out.println("<<<===== STUDENT MANAGEMENT SYSTEM =====>>>");

        boolean menu = true;

        while (menu){
            System.out.println();
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.println();

            System.out.print("Enter here: ");
            int choice = input.nextInt();
            input.nextLine();
            System.out.println();

                switch (choice) {
                    case 1:
                        System.out.println(">>>===== ADD STUDENT =====<<<");
                        System.out.print("Student ID no.: ");
                        String studentIdNo = input.nextLine();

                        System.out.print("First Name: ");
                        String firstName = input.nextLine();

                        System.out.print("Last Name: ");
                        String lastName = input.nextLine();

                        System.out.print("Course: ");
                        String course = input.nextLine();

                        System.out.print("Year Level: ");
                        int yearLevel = input.nextInt();
                        input.nextLine();

                        System.out.print("Email: ");
                        String email = input.nextLine();
                        System.out.println();

                        management.addStudent(studentIdNo, firstName, lastName, course, yearLevel, email);
                        System.out.println("Successfully added a student!");
                        System.out.println(">>>=======================<<<");
                        System.out.println();
                
                        break;
            
                    case 2:
                        System.out.println(">>>===== VIEW STUDENTS =====<<<");
                        management.viewStudents();
                        break;

                    case 3:
                        System.out.println();
                        System.out.println(">>>===== UPDATE STUDENT =====<<<");
                        System.out.print("Student ID no.: ");
                        String sid = input.nextLine();
                        System.out.println();

                        System.out.println("1. Update First Name");
                        System.out.println("2. Update Last Name");
                        System.out.println("3. Update Course");
                        System.out.println("4. Update Year Level");
                        System.out.println("5. Update Email");
                        System.out.println();

                        System.out.print("Enter here: ");
                        int op = input.nextInt();
                        input.nextLine();

                        
                        switch (op){
                            case 1:
                                System.out.print("Update First Name: ");
                                String updatedFirstName = input.nextLine();
                                management.updateFirstName(sid, updatedFirstName);
                                break;
                            case 2:
                                System.out.print("Update Last Name: ");
                                String updatedLastName = input.nextLine();
                                management.updateLastName(sid, updatedLastName);
                                break;
                            case 3:
                                System.out.print("Update Course: ");
                                String updatedCourse = input.nextLine();
                                management.updateCourse(sid, updatedCourse);
                                break;
                            case 4:
                                System.out.print("Update Year Level: ");
                                int updatedYearlevel = input.nextInt();
                                input.nextLine();
                                management.updateYearlevel(sid, updatedYearlevel);
                                break;
                            case 5:
                                System.out.print("Update Email: ");
                                String updatedEmail = input.nextLine();
                                management.updateEmail(sid, updatedEmail);
                                break;
                            default:
                                System.out.println("Invalid!");
                                break;

                        }
                        break;
                    
                    case 4:
                        System.out.println();
                        System.out.println(">>>===== DELETE STUDENT =====<<<");
                        System.out.print("Student ID no.: ");
                        String did = input.nextLine();
                        
                        if (management.displayStudent(did)){
                            System.out.println();
                            System.out.println("1. Delete");
                            System.out.println("2. Cancel");
                            System.out.println();

                            System.out.print("Enter here: ");
                            int dchoice = input.nextInt();
                            input.nextLine();

                            if(dchoice == 1){
                                management.deleteStudent(did);
                            }
                
                            switch (dchoice){
                                case 1:
                                    management.deleteStudent(did);
                                    System.out.println();
                                    break;
                                case 2:
                                    break;
                                default:
                                    System.out.println("Invalid!");
                                    break;
                            }
                        }
                        break;
                    case 5:
                        System.out.println();
                        System.out.println("Thank you for using the Student Management System!");
                        System.out.println("<<<============================================>>>");

                        menu = false;

                        break;
                    default:
                        System.out.println();
                        System.out.println("Invalid!");
                        
                        break;
                }
        }
    }

}

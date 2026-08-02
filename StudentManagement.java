public class StudentManagement {
    
    Student[] students = new Student[100];
    int count = 0;

    public void addStudent(String studentIdNo, String firstName, String lastName, String course, int yearLevel, String email){

        Student student = new Student();

        student.studentIdNo = studentIdNo;
        student.firstName = firstName;
        student.lastName = lastName;
        student.course = course;
        student.yearLevel = yearLevel;
        student.email = email;

        students[count] = student;
        count++;
    }

    public void viewStudents(){

        if (count == 0){
            System.out.println("No student enrolled!");
            return;
        }

        for (int i = 0; i < count; i++){

            System.out.println("Student ID no.: " + students[i].studentIdNo);
            System.out.println("Name: " + students[i].firstName + " " + students[i].lastName);
            System.out.println("Course: " + students[i].course);
            System.out.println("Year Level: " + students[i].yearLevel);
            System.out.println("Email: " + students[i].email);
            System.out.println("===============================");
        }
    }

    public void updateFirstName(String sid, String updatedFirstName){

        boolean found = false;

        for (int i = 0; i < count; i++){
            if (sid.equals(students[i].studentIdNo)){
                System.out.println();
                
                students[i].firstName = updatedFirstName;

                System.out.println("Student updated successfully!");
                System.out.println(">>>==========================<<<");
                found = true;
                
                break;
            }
        }
            if (!found){
                System.out.println("Student is not enrolled!");
                System.out.println(">>>==========================<<<");
            }
    }
    
    public void updateLastName(String sid, String updatedLastName){

        boolean found = false;

        for (int i = 0; i < count; i++){
            if (sid.equals(students[i].studentIdNo)){
                System.out.println();
                
                students[i].lastName = updatedLastName;

                System.out.println("Student updated successfully!");
                System.out.println(">>>==========================<<<");
                found = true;
                
                break;
            }
        }
            if (!found){
                System.out.println("Student is not enrolled!");
                System.out.println(">>>==========================<<<");
            }
    }

    public void updateCourse(String sid, String updatedCourse){

        boolean found = false;

        for (int i = 0; i < count; i++){
            if (sid.equals(students[i].studentIdNo)){
                System.out.println();
                
                students[i].course = updatedCourse;

                System.out.println("Student updated successfully!");
                System.out.println(">>>==========================<<<");
                found = true;
                
                break;
            }
        }
            if (!found){
                System.out.println("Student is not enrolled!");
                System.out.println(">>>==========================<<<");
            }
    }

    public void updateYearlevel(String sid, int updatedYearlevel){

        boolean found = false;

        for (int i = 0; i < count; i++){
            if (sid.equals(students[i].studentIdNo)){
                System.out.println();
                
                students[i].yearLevel = updatedYearlevel;

                System.out.println("Student updated successfully!");
                System.out.println(">>>==========================<<<");
                found = true;
                
                break;
            }
        }
            if (!found){
                System.out.println("Student is not enrolled!");
                System.out.println(">>>==========================<<<");
            }

    }

    public void updateEmail(String sid, String updatedEmail){

        boolean found = false;

        for (int i = 0; i < count; i++){
            if (sid.equals(students[i].studentIdNo)){
                System.out.println();

                students[i].email = updatedEmail;
                found = true;

                System.out.println("Student updated successfully!");
                System.out.println(">>>==========================<<<");
                break;
            }
        }
            if(!found){
                System.out.println("Student is not enrolled!");
                System.out.println(">>>==========================<<<");
            }
    }

    public boolean displayStudent(String sid){

        for(int i = 0; i < count; i++){
            if (sid.equals(students[i].studentIdNo)){

                System.out.println();
                System.out.println("Student ID no.: " + students[i].studentIdNo);
                System.out.println("Name: " + students[i].firstName + " " + students[i].lastName);
                System.out.println("Course: " + students[i].course);
                System.out.println("Year Level: " + students[i].yearLevel);
                System.out.println("Email: " + students[i].email);

                return true;
            }
        }

        System.out.println("Student is not enrolled!");
        return false;
    }

    public void deleteStudent(String did){

        for(int i = 0; i < count; i++){

            if (did.equals(students[i].studentIdNo)){

                for (int j = i; j < count - 1; j++ ){
                    students[j] = students[j + 1];
                }
                
                students[count - 1] = null;
                count--;

                System.out.println("Student deleted successfully!");
                System.out.println(">>>==========================<<<");
                return;
            }
        }

        
    }

}

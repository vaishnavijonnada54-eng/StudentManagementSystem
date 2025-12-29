import java.util.Scanner;

public class StudentManagement {
     String name;
     int number_subjects;
     int[] marks;
     int Total=0;
     float percentage=0;

        void CalculateTotal()
        {
            for(int i=0;i<marks.length;i++)
            {
               Total+=marks[i];
            }
        }
        void CalculatePercentage()
        {
            percentage=(float)Total/number_subjects;
        }
        void CalculateGrade()
        {
            if(percentage>=90.0)
            {
                System.out.println("GRADE A");
            }
            else if(percentage<90.0 && percentage>=80.0)
            {
                System.out.println("GRADE B");
            }
            else if(percentage<80.0 && percentage>=70.0)
            {
                System.out.println("GRADE C");
            }
            else if(percentage<70.0 && percentage>=60.0)
            {
                System.out.println("GRADE D");
            }
            else {
                System.out.println("GRADE F");
            }
        }
    void display() {
        System.out.println("Student Name:" + name + "\nNumber of subjects:" + number_subjects);
        System.out.print("Student Marks:");
        for (int i : marks) {
            System.out.print(i + " ");
        }
        System.out.println("\nTotal Marks:"+Total);
        System.out.println("Percentage Of Student:"+percentage);

    }

    public  static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        StudentManagement obj=new StudentManagement();

        System.out.print("Enter Student Name:");
        obj.name=sc.nextLine();

        System.out.print("Enter Number of Subjects:");
        obj.number_subjects=sc.nextInt();

        obj.marks=new int[obj.number_subjects];

        System.out.print("Enter Marks:");
        for(int i=0;i<obj.number_subjects;i++)
        {
            obj.marks[i]=sc.nextInt();
        }
        obj.CalculateTotal();
        obj.CalculatePercentage();
        obj.display();
        obj.CalculateGrade();
    }
}


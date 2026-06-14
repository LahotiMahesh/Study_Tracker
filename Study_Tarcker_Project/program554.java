import java.util.*;
import java.time.LocalDate;

//Done
class StudyLog
{
    public LocalDate Date;
    public String Subject;
    public Double Duration;
    public String Description;

    public StudyLog(LocalDate A,String B,Double C,String D)
    {
        this.Date  = A;
        this.Subject = B;
        this.Duration = C;
        this.Description = D;
    }

    @Override
    public String toString()
    {
        return Date + " | " + Subject + " | " + Duration + " | " + Description;
    }

    //Getter Method
    public LocalDate getDate()
    {
        return Date;
    }

    public String getSubject()
    {
        return Subject;
    }

    public Double getDuration()
    {
        return Duration;
    }

    public String getDescription()
    {
        return Description;
    }

}

class StudyTracker
{
    //DataStructure to hold the data about study
    private ArrayList <StudyLog> Database = new ArrayList <StudyLog> ();

    public void InsertLog()
    {
        Scanner Scanerobj = new Scanner(System.in);

         System.out.println("--------------------------------------------------------------------");
         System.out.println("---------- Please enter the valid details of your study ------------");
         System.out.println("---------------------------------------------------------------------");

         LocalDate Dateobj = LocalDate.now();

         System.out.println("Please Provide the Name of Subject like C/C++,Java/OS/DS");
         String sub = Scanerobj.nextLine();

         System.out.println("Enter the time period of your study in hours");
         double dur = Scanerobj.nextDouble();
         Scanerobj.nextLine();

         System.out.println("Please Provide the description about the study for future reference");
         String desc = Scanerobj.nextLine();

         StudyLog StudyObj = new StudyLog(Dateobj, sub , dur , desc);

         Database.add(StudyObj);

         System.out.println("Study Log gets store Succussfully");
         System.out.println("--------------------------------------------------------------------");

    }

    public void DisplayLog()
    {
        System.out.println("--------------------------------------------------------------------");
      
        if(Database.isEmpty())
        {
            System.out.println("Nothing to Display as Database is Empty");
            System.out.println("--------------------------------------------------------------------");

            return;
        }

        System.out.println("--------------------------------------------------------------------");
        System.out.println("----------- Log Report from Marvellous StudyTracker ----------------");
        System.out.println("--------------------------------------------------------------------");
   
        for(StudyLog sobj : Database)
        {
            System.out.println(sobj);
        }
        System.out.println("--------------------------------------------------------------------");


    }
}

class program554     //Study TrackerStarter
{
    public static void main(String A[])
    {
         StudyTracker stobj = new StudyTracker();

         stobj.DisplayLog();

         stobj.InsertLog();
         stobj.InsertLog();
         stobj.InsertLog();

         stobj.DisplayLog();
    }
}

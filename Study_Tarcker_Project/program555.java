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

class program555     //Study TrackerStarter
{
    public static void main(String A[])
    {
         StudyTracker stobj = new StudyTracker();

        Scanner ScanerObj = new Scanner(System.in);
        int iChoice = 0;

        System.out.println("--------------------------------------------------------------------");
        System.out.println("Welcome to Marvellous Study Traker Application");
        System.out.println("--------------------------------------------------------------------");

        do
        {
            System.out.println("Please select appropiate option");
            System.out.println("1 : Insert new log into Database");
            System.out.println("2 : View All Study logs");
            System.out.println("3 : Summary of Study log by Date");
            System.out.println("4 : Summary of Study log by Subject");
            System.out.println("5 : Export Study log to CSV file");
            System.out.println("6 : Exit the Application");

            iChoice = ScanerObj.nextInt();

            switch(iChoice)
            {
                case 1:    //Insert new log into Database
                     stobj.InsertLog();
                      break;

                case 2:   //View All Study logs
                     stobj.DisplayLog();
                      break;

                case 3:   //Summary of Study log by Date

                      break;

                case 4:    //Summary of Study log by Subject

                      break;

                case 5:    //Export Study log to CSV file

                      break;

                case 6:    //Exit the Application
                     System.out.println("--------------------------------------------------------------------");         
                     System.out.println("Thankyou for Using Marvellous Study log Application");
                     System.out.println("--------------------------------------------------------------------");         

                      break;

                default:
                     System.out.println("Please Enter the valid input");
            }
        }
        while(iChoice != 6);

    }
}

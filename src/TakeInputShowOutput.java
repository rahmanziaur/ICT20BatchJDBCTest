import java.util.Scanner;
import java.util.List;

public class TakeInputShowOutput {

        public static void main(String[] args)
        {
            System.out.println("Full Name: ");
            Scanner scanner = new Scanner(System.in);
            String name = scanner.nextLine();
            //System.out.print(name);
            ServClass serviceClass = new ServClass();
            serviceClass.InsetDB(name);

            List<Student> students = serviceClass.ReadFromDB();

            if (students!=null){
                for(int i=0; i<students.size(); i++){
                    Student std = students.get(i);
                    System.out.println(std.getId()+" "+std.getFullName());
                }
            }

        }
}



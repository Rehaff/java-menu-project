package practice;

import java.util.ArrayList;
import java.util.Scanner;

public class Practice {

    public static void main(String[] args) {
Scanner input =new Scanner (System.in);

        ArrayList<String> names =new ArrayList<>();
    
        int choose;
        boolean run=true;
        while(run){
            System.out.println("Choose from the menu: \n 1-Add names \n 2-display names \n 3-Search \n 4-Exit\n ");
        choose=input.nextInt();
        input.nextLine();
        switch (choose){
            case 1:
                System.out.println("add name:");
                String name=input.nextLine();
                names.add(name);
                break;
            
            case 2:
                System.out.println("display names:");
                 for (int i=0;i<names.size();i++){
                     System.out.println(names.get(i));}
                break;
            
            case 3:
                System.out.println("enter name:");
                String sear =input.nextLine();
               if(names.contains(sear)){
                   System.out.println("name found");}
                   else
                   System.out.println("name not found");
                break;
            
            case 4:
                System.out.println("end of program");
                run=false;
                break;
                
            default:
                System.out.println("invaild! choose from 1 to 4");
                        
            
    }}}
    
}
package task3;
import java.util.Scanner;
import java.util.Arrays;

public class Main{
    
    void main(){
        Scanner sca = new Scanner(System.in);    

        IO.print("Enter A number of children:");
        int NumberofChildren = sca.nextInt();
        IO.print("");
        sca.nextLine();

        Child[] childrenarr =new Child[NumberofChildren];

        for(int i = 0 ; i< childrenarr.length ; i++){
            IO.print("Enter Children Number " + (i+1) + "'s Name: ");
            childrenarr[i] = new Child(sca.nextLine());
        }

        for(Child a : childrenarr){
            IO.print(a);
        }
        
        IO.print("Entering the name of the 'giver' starting " + //
                    "with 'q' terminates the program");

        char q = 0;
        while( q != 'q'){
            IO.print("Enter names of 'giver' and 'receiver' : ");
            
            String name1 = sca.next();

            if(name1.charAt(0) == 'q'){
                q = 'q';
                continue;
            }

            if(Child.getChildByName(childrenarr , name1) == null){
                IO.print("No child with the name " + name1);
                continue;
            }
            String name2 = sca.next();

            if(name1.charAt(0) == 'q'){
                q = 'q';
                continue;
            }

            if(Child.getChildByName(childrenarr , name2) == null){
                IO.print("No child with the name " + name2);
                continue;
            }

            Child child1 = Child.getChildByName(childrenarr, name1);
            Child child2 = Child.getChildByName(childrenarr, name2);
            child1.givesCandyTo(child2);

            for(Child a : childrenarr){
            IO.print(a);
        }
        }
    }
}
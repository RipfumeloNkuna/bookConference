
package oop.ct2.bookconference;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import oop.ct2.author.Author;


public class BookConference {

    public static String mostBooks(ArrayList<Author> author)
    {
        String name="";
        int max=0;
       // int index=0;
        
        /*for(int i=0;i<author.size();i++)
        {
            if(author.get(i).getNumberOfBooks()>max)
            {
              max=author.get(i).getNumberOfBooks();
               name=author.get(index).getName();
            }
            
           
        }*/
        
        for(Author i:author)
        {
            if(i.getNumberOfBooks()>max)
            {
                max=i.getNumberOfBooks();
               name=i.getName();
            }
        }
        
        return name;
    }
    
    public static int targetAgeOfAuthor(ArrayList<Author> author, String nameS)
    {
        int age=-1;
        int index=0;
        
        for(int i=0;i<author.size();i++)
        {
            if(author.get(i).getName().equalsIgnoreCase(nameS))
            {
                index=i;
                break;
            }
            
            age=author.get(index).getTargetAge();
        }
        
        return age;
    }
    
    public static void  registerAuthor(String inputName, int number_Books, int target_Age, ArrayList<Author> author)
    {  
        Author auth=new Author(inputName,number_Books,target_Age) ;
         author.add(auth);
    }
    
    public static void main(String[] args) {
       
        String[] bookInfoArray = {
            "Smith#10#7",
            "Johnson#5#5",
            "Williams#8#10",
            "Jones#12#6",
            "Brown#3#8",
            "Davis#6#9",
            "Miller#9#12",
            "Wilson#15#4",
            "Moore#7#11",
            "Taylor#4#3",
            "Ava#11#13",
            "Olivia#2#2",
            "Emily#13#11",
            "Emma#6#8",
            "Benjamin#10#5"
        };
		
		
        ArrayList < Author > author=new ArrayList < Author >();
        
        for(int i=0;i<bookInfoArray.length;i++)
        {
            String[] bookSplit=bookInfoArray[i].split("#");
            
            String nameAuthor=bookSplit[0];
            int numBooks=Integer.parseInt(bookSplit[1]);
            int target_Age=Integer.parseInt(bookSplit[2]);
            
            Author b=new Author(nameAuthor,numBooks,target_Age);
            
            author.add(b);
        }
        
        String inputName=JOptionPane.showInputDialog(" enter the name of an author");
        String inputNumber= JOptionPane.showInputDialog("enter thenumber of books");
       
        int number_Books=Integer.parseInt(inputNumber);
        
        String inputT_Age=JOptionPane.showInputDialog("enter target age");
        int target_Age=Integer.parseInt(inputT_Age);
        
        
        registerAuthor(inputName,  number_Books,target_Age, author);
    
        String nameS=JOptionPane.showInputDialog("enter the name you are looking for");
        
       int age= targetAgeOfAuthor( author, nameS);
    
       if(age==-1)
       {
           JOptionPane.showMessageDialog(null, "the author was not found ");
       }
       else
       {
          JOptionPane.showMessageDialog(null,"the target age for the book "+nameS+" is : "+age) ;
       }
       
     String  highestSelling=mostBooks(author);
     
     JOptionPane.showMessageDialog(null,highestSelling+" had the highest number of books published");
    }
    
}

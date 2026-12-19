import java.util.*;

public class main
{
    public static String encrypt(String text, int shift) 
    {
        StringBuilder result= new StringBuilder();
    
        for(char character: text.toCharArray())
        {
            if(Character.isLetter(character))
            {
                char base=Character.isLowerCase(character)?'a':'A';
                char shifted=(char)((character-base+shift)%26+base);
                result.append(shifted);
            }
            else
            {
                result.append(character);
            }
        }
        return result.toString();
        
    }
    
    
    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter text to encrypt: ");
        String text=sc.nextLine();
        
        System.out.println("enter shift key from 0-25: ");
        int key=sc.nextInt();
        
        String encrypted=encrypt(text, key);
        System.out.println("encrypted text: "+encrypted);
    }
}



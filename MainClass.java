import java.util.Scanner; 
//Program to demonstrate Inheritance and Method Overriding 
//Print old features first, then updated features 
class WhatsApp 
{ 
    void features() 
    { 
    System.out.println("Old WhatsApp Features:"); 
    System.out.println("1. Text Messaging"); 
    System.out.println("2. Send Photos"); 
    } 
}
class WhatsAppV2 extends WhatsApp 
{ 
//Overriding Parent Method 
    void features() 
    { 
    // Calling parent class method 
        super.features(); 
        System.out.println("\nNew Updated Features:"); 
        System.out.println("3. Voice Call"); 
        System.out.println("4. Video Call"); 
    } 
void operation() 
{ 
    Scanner sc = new Scanner(System.in); 
    System.out.println("\nWhich operation do you want to perform?"); 
    System.out.println("1. Text Message"); 
    System.out.println("2. Send Photo"); 
    System.out.println("3. Voice Call"); 
    System.out.println("4. Video Call"); 
    System.out.print("Enter your choice: "); 
    int choice = sc.nextInt(); 
switch(choice) 
{ 
    case 1: 
    System.out.println("Text Message Sent Successfully"); 
    break; 
    case 2: 
    System.out.println("Photo Sent Successfully"); 
    break; 
    case 3: 
    System.out.println("Voice Call Started"); 
    break; 
    case 4: 
    System.out.println("Video Call Started"); 
    break; 
    default: 
    System.out.println("Invalid Choice"); 
    sc.close(); 
} 
} 
} 
public class MainClass 
{ 
public static void main(String[] args) 
{ 
WhatsAppV2 w1 = new WhatsAppV2(); 
w1.features(); // Prints old + new features 
w1.operation(); // Ask user for operation 
} 
}
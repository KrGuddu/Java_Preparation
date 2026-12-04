//Q: How to take i/p from string builder

package OOPs;
import java.util.Scanner;

public class StringBuilder_Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder(sc.nextLine());
        System.out.println(sb);
    }
}


//sc.nextLine() reads an entire line of text input (including spaces) as a String until the user presses the Enter key.
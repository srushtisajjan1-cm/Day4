package String;

public class ReverseString {
    static void main(String[] args) {
        String str1 = "oolleH";
        String reverse = " ";
        for (int i = str1.length() - 1; i >= 0; i--) {
            reverse = reverse + str1.charAt(i);
        }
        System.out.println("Reversed strings is:"+reverse);
        }
    }




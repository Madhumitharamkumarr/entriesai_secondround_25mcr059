
import java.util.Scanner;
public class frequencycounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String str = sc.nextLine();
        String[] words = str.split(" ");
        int[] freq = new int[words.length];

        for(int i = 0; i < words.length; i++){
            freq[i] = 1;
            for(int j = i + 1; j < words.length; j++){
                if(words[i].equals(words[j])){
                    freq[i]++;
                    words[j] = "0";
                }
            }
        }
        int maxFreq = Integer.MIN_VALUE;
        System.out.println("Word Frequency:");
        for(int i = 0; i < words.length; i++){
            if(words[i] != "0" && freq[i] > maxFreq){
                maxFreq = freq[i];
            }
        }
        for(int i = 0; i < words.length; i++){
            if(words[i] != "0" && freq[i] == maxFreq){
                System.out.println(words[i] + ": " + freq[i]);
            }
        }

    }
}
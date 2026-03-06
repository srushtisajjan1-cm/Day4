package String;

public class CharacterFrequency {
    static void main(String[] args) {
        System.out.println('A'-'a');//65 - 97
        System.out.println((char)('A'+32));
        System.out.println((char)('a'-32));
        String str = "srushtiiims";
        int[] freq = new int[26];//all alphabets included
        //pan-gram
        //a quick brown fox jumps over the lazy dog
        for(int i=0;i<str.length();i++){
            freq[str.charAt(i)-'a']++;
        }
        for(int i =0;i<26;i++){
            if(freq[i]>0)
            {
                System.out.println((char)(i+'a')+"->"+freq[i]);
            }
        }

    }
}

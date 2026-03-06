public class PalindromeCheckerApp {
    public static void main(String[] args){
        String phrase = "jisvin";
        String newphrase = "";
        int i,n;
        n = phrase.length();
        for(i=n-1;i>=0;i--)
        {
            newphrase += phrase.charAt(i);
        }
        System.out.println("the orginal string is : "+phrase);
        System.out.println("the reversed string is : "+newphrase);
    }
}
package StringAll;

public class OccuranceOfCharInString {

	public static void main(String[] args) {
        String str ="anjalika na";
        int count =occurance(str,'a');
        System.out.println("In String:"+ str + "---" +"Occurance of char a:"+ count);
    }
    
    public static int occurance(String str,char ch)
    {
        int count =0;
       for(int i=0;i<=str.length()-1;i++)
       {
           if(str.charAt(i)==ch)
           {
               count++;
           }
       }
        return count;
    }

}

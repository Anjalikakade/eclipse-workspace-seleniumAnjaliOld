package StringAll;

public class ConsonantVowelPrint {

	public static void main(String[] args) 
	{
		String str="Pending@123";
        String[] s =str.split("@");
        //p-consonant and e-vowel
        //a e i o u
          char[] a= s[0].toCharArray();
        //char[] a=str.toCharArray();
        for(char ch: a)
        {
        	//if(ch=='a' || ch=='i' || ch=='o'|| ch=='u'|| ch=='e')
        	//or below both are working
            if("aeiouAEIOU".indexOf(ch)!=-1)
            {
                System.out.println(ch +": is vowel");
            }
            else 
             System.out.println(ch +": is Consonant");
        }

	}

}

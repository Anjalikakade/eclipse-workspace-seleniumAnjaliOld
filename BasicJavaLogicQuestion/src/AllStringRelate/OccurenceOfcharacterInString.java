package AllStringRelate;

public class OccurenceOfcharacterInString {

	public static void main(String[] args) 
	{
		String str ="anjaliak";
		char ch= 'a';
		int count = findOccurence(str,ch);
		System.out.println("In String:"+" "+str+ " " +" Character"+" "+ch+" "+"occurrence is:"+count);

	}
	public static int findOccurence(String str,char ch)
	{
		int count=0;
		
		for(int i=0;i<str.length();i++)
		{
			if(str.charAt(i)==ch)
			{
				count ++;
			}
		}
		return count;
	}

}

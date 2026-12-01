package AllStringRelate;

public class ReplaceSpecialCharacter {

	public static void main(String[] args)
	{
		String str= "j%kj&h@n<dc";
		String newstr=str.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(newstr);

	}

}

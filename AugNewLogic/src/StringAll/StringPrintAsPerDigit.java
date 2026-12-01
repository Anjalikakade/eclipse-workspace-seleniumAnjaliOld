package StringAll;

public class StringPrintAsPerDigit {

	public static void main(String[] args) 
	{
		String str="is2 good3 pun1e";
        String[] a=str.split(" ");
        String[] na = new String[a.length];
        for(String each : a)
        {
            String num = each.replaceAll("[^0-9]","");
            int pos =Integer.parseInt(num);
            String word = each.replaceAll("[0-9]","");
             //System.out.println(pos);
             //System.out.println(word);
             na[pos-1]=word;
        }
        System.out.println(String.join(" ",na));
        System.out.println("Try programiz.pro");

	}

}

package StringAll;

public class FirstLastCharString {

	 public static void main(String[] args) {
	        String str ="helow xpy";
	        //find first and last char from string
	        char a[]=str.toCharArray();
	        int len = a.length;
	        System.out.println("String length: " + len);
	        System.out.println("First char: "  + a[0]);
	        System.out.println("Last Char: " + a[len-1]);
	    }

}

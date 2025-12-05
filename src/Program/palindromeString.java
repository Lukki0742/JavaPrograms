package Program;

public class palindromeString {

	
	public static void main(String[] args) {
		
		String str="MADAMM";
		String orgstr=str;
		String rev="";
		int len=str.length();
		
		for(int i=len-1;i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}
		
		
		
		if (orgstr.equals(rev))
				{
			System.out.println(orgstr + " is palindrome");
				}
		else
		{
			System.out.println(orgstr + " is not palindrome");	
		}
	}
	}

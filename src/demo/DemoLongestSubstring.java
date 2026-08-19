package demo;

public class DemoLongestSubstring {

	private static final String String = null;
	public static void main(String[] args) {
	final String s="abaabcdefdef";
	String sub="";
	sub=longestPalindrome(s);
	System.out.println(sub);

	}
	public static String longestPalindrome(String s){
		int start=0,end=0;
		for (int i=0;i<s.length();i++){
		int len1=expandFromCenter(s,i,i+1);
		int len2=expandFromCenter(s,i,i);
		int len=Math.max(len1, len2);
		//System.out.println("for i  "+i +"  and len1=    " + len1 + "  and len2=    "+len2);
		if (end-start<len){
		start=i-(len-1)/2;
		end=i+len/2;
		//System.out.println("for i  " +i +"  and start=    " + start + "  and end=    "+end);
		}
		}
		int deletefromstart=start;
		int deletefromend=s.length()-end-1;
		System.out.println("BaseString = "+s+"  remove from start = "+deletefromstart +" " +"remove from end = "+deletefromend);
		return s.substring(start, end+1);
		
	}
	public static int expandFromCenter(String s,int i,int j){
		while (i>=0 && j<s.length() && s.charAt(i)==s.charAt(j)){
			i--;
			j++;
		}
		return j-i-1;
		
	}
	

}

package demo;

public class DemoTest6 {
	//reverse every letter
	//reverse the whole string

	public static void main(String[] args) {
		String s="This is my home";
		String result="";
		String[] arr=s.split(" ");
		for (int i=0;i<arr.length;i++){
			char [] c=arr[i].toCharArray();
			String temp="";
			for (int j=c.length-1;j>=0;j--){
				temp+=c[j];
			}
			result+=temp+" ";
		}
		System.out.println(result);
		int n=arr.length;
		String[]b=new String[n];
		int m=n;
		for (int l=0;l<n;l++){
			b[m-1]=arr[l];
			m=m-1;
			
		}
		String revresult="";
		for (int i=0;i<n;i++){
			revresult+=b[i]+" ";}
		System.out.println(revresult);
	}

}

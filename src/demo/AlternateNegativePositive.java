package demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class AlternateNegativePositive {
	public static void main(String[] args) {
        // Array Initialization.
        ArrayList<Integer> A = new ArrayList<>(Arrays.asList(1, 2, -4, -5));
        ArrayList<Integer> ans = RearrangebySign(A);

        for (int i = 0; i < ans.size(); i++) {
            System.out.print(ans.get(i) + " ");
        }
        System.out.println();
        ArrayList<Integer> A2 = new ArrayList<>(Arrays.asList(1,2,3,-1,-2,5,6,-6));
        int n=A2.size();
        ArrayList<Integer> ans2 = RearrangebySignvar2(A2,n);

        for (int i = 0; i < ans2.size(); i++) {
            System.out.print(ans2.get(i) + " ");
        }
    }

	private static ArrayList<Integer> RearrangebySign(ArrayList<Integer> a) {
		int n=a.size();
		ArrayList<Integer> ans = new ArrayList<>(Collections.nCopies(n, 0));
		int pos=0,neg=1;
		for (int i=0;i<a.size();i++){
		if (a.get(i)<0){
			ans.set(neg, a.get(i));
			neg+=2;
		}
		else{
			ans.set(pos, a.get(i));
			pos+=2;
		}
		
	}
	return ans;

}
	
	public static ArrayList<Integer> RearrangebySignvar2(ArrayList<Integer> a, int n) {
		ArrayList<Integer>pos=new ArrayList<>();
		ArrayList<Integer>neg=new ArrayList<>();
		for (int i = 0; i < n; i++) {
			if (a.get(i) > 0)
				pos.add(a.get(i));
			else
				neg.add(a.get(i));
		}
		pos=(ArrayList<Integer>) pos.stream().sorted().collect(Collectors.toList());
		neg=(ArrayList<Integer>) neg.stream().sorted().collect(Collectors.toList());
		if (pos.size()<neg.size()){
			for (int i=0;i<pos.size();i++){
				a.set(2*i, pos.get(i));
				a.set(2*i+1, neg.get(i));
			}
			int index=pos.size()*2;
			for (int i=pos.size();i<neg.size();i++){
			a.set(index, neg.get(i));
			index++;
			}
		}
		else{
			for(int i=0;i<neg.size();i++){
				a.set(2*i, pos.get(i));
				a.set(2*i+1, neg.get(i));
			}
			int index=neg.size()*2;
			for (int i=neg.size();i<pos.size();i++){
				a.set(index, pos.get(i));
				index++;
			}
		}
		return a;
		
	}
}


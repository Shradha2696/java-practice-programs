package demo;

import java.util.HashMap;
import java.util.Map;

public class maxsumarraylength {

	/*public static void maxsumarraylength(int arr[],int sum) {
		int cursum=0;
		int start=0;int end=-1;
		long max=Long.MIN_VALUE;
		int length=0;
		HashMap<Integer,Integer> hmap=new HashMap<Integer,Integer>();
		for (int i=0;i<arr.length;i++){
			cursum+=arr[i];
			if(cursum-sum ==0){
				start=0;
				end=i;
			}
			if (hmap.containsKey(cursum-sum)){
			start=hmap.get(cursum-sum)+1;
			end=i;
			length=end-start+1;
			
			
		if (length<max){
			max=length;
			break;
		}
		
			}
			else{
			hmap.put(cursum,i);
		continue;
		}
		}
		if (end==-1){
			System.out.println("notfoud");
		}
		else{
			System.out.println(start +" "+end+" "+length);
		}
		
	}

	public static void main(String[] args) {
		int []arr={10,15,-5,-15,-10,5};
		maxsumarraylength(arr,5);

	}*/




    public static void getLongestSubarray(int []a, int k) {
        int n = a.length; // size of the array.

        Map<Integer, Integer> preSumMap = new HashMap<>();
        int sum = 0;
        int start=0,end= -1;
        int minLen = n;
        int count=0;
        for (int i = 0; i < n; i++) {
            //calculate the prefix sum till index i:
            sum += a[i];

            // if the sum = k, update the minLen:
            if (sum == k) {
                minLen = Math.min(minLen, i + 1);
                start=0;
                end=i;
                count++;
            }

            // calculate the sum of remaining part i.e. x-k:
            int rem = sum - k;

            //Calculate the length and update maxLen:
            if (preSumMap.containsKey(rem)) {
                int len = i - preSumMap.get(rem);
                if (len<minLen){
                start=preSumMap.get(rem)+1;
                end=i;}
                minLen = Math.min(minLen, len);
            }

            //Finally, update the map checking the conditions:
            if (!preSumMap.containsKey(sum)) {
                preSumMap.put(sum, i);
                
            }
        }
        if(end == -1){
        	System.out.println("Not found");
        }
        else{
        	System.out.println("start: "+ start+" end: " +end);
        System.out.println("Min length is  : "+ minLen);  }

        
    }
    public static int findAllSubarraysWithGivenSum(int arr[], int k) {
        int n = arr.length; // size of the given array.
        Map<Integer, Integer> mpp = new HashMap<>();
        int preSum = 0, cnt = 0;

        mpp.put(0, 1); // Setting 0 in the map.
        for (int i = 0; i < n; i++) {
            // add current element to prefix Sum:
            preSum += arr[i];

            // Calculate x-k:
            int remove = preSum - k;

            // Add the number of subarrays to be removed:
            cnt += mpp.getOrDefault(remove, 0);

            // Update the count of prefix sum
            // in the map.
            mpp.put(preSum, mpp.getOrDefault(preSum, 0) + 1);
        }
        return cnt;
    }

    public static void main(String[] args) {
       // int[] a = { 0, -1, 1,2,-1,2,1};
    	int []a={10,15,-5,-15,20,-10,25};
        int k = 5;
        getLongestSubarray(a, k); 
        int[] arr = {3, 1, 2, 4};
        int count = 6;
      //  int cnt = findAllSubarraysWithGivenSum(arr, count);
    }
}



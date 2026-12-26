package TWOPOINTER;

public class StringCompression {
    public int compress(char[] chars) {
        int left = 0;
        int count = 0;
        for (int right = 0; right < chars.length; right++) {
            count++;
            if (right == chars.length - 1 || chars[right] != chars[right + 1]) {
                chars[left++] = chars[right];
                if (count > 1) {
                    for (char digit : Integer.toString(count).toCharArray()) {
                        //The inner loop is necessary to
                        // handle multi-digit counts.
                        //For example, 12 consecutive occurrences of a must be stored as ['a', '1', '2'].
                        chars[left++] = digit;
                    }
                }

                count = 0;
            }
        }

        return left;
    }
    //complexity
    public static void main(String[] args) {
        StringCompression obj = new StringCompression();
        char[] chars = {'a', 'a', 'b', 'b', 'c', 'c', 'c'};
        int newLength = obj.compress(chars);
        System.out.println("New length after compression: " + newLength);
        System.out.print("Array after compression: ");
        for (int i = 0; i < newLength; i++) {
            System.out.print(chars[i] + " ");
        }
    }
}

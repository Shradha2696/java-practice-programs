package Math;

public class ExcelSheetColumnTitle {
    public String convertToTitle(int columnNumber) {
        String ans="";
        while(columnNumber!=0){
            columnNumber--;
            int ch = 'A'+columnNumber%26;
            ans = (char)ch+ans;
            columnNumber = columnNumber/26;
        }

        return ans;
    }

    public static void main(String[] args) {
        ExcelSheetColumnTitle esc = new ExcelSheetColumnTitle();
        int columnNumber = 99; // Example input
        String result = esc.convertToTitle(columnNumber);
        System.out.println("The Excel sheet column title for column number " + columnNumber + " is: " + result);
    }
}

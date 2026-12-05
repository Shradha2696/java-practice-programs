package Math;

public class DayOfYear {
    public int dayOfYear(String date) {
        String[] parts = date.split("-");
        int day=Integer.parseInt(parts[2]);
        int month=Integer.parseInt(parts[1]);
        int year=Integer.parseInt(parts[0]);
        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if((year%4==0 && year%100!=0) || (year%400==0)) {
            daysInMonth[1] = 29; // February has 29 days in a leap year
        }
        for(int i=0;i<month-1;i++) {
            day+=daysInMonth[i];
        }

return day;
    }
    public static void main(String[] args) {
        DayOfYear dy = new DayOfYear();
        String date = "2023-03-01";
        int result = dy.dayOfYear(date);
        System.out.println(result);
    }
}

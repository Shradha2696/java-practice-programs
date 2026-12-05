package Math;

public class CountDaysSpentTogether {
    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        int[] daysInMonth = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        // Convert dates to day of the year
        int arriveAliceDay = convertToDayOfYear(arriveAlice, daysInMonth);
        int leaveAliceDay = convertToDayOfYear(leaveAlice, daysInMonth);
        int arriveBobDay = convertToDayOfYear(arriveBob, daysInMonth);
        int leaveBobDay = convertToDayOfYear(leaveBob, daysInMonth);

        // Calculate the overlap
        int startOverlap = Math.max(arriveAliceDay, arriveBobDay);//we are taking max because we want the later arrival date to start counting the overlap
        int endOverlap = Math.min(leaveAliceDay, leaveBobDay);//we are taking min because we want the earlier leave date to end counting the overlap

        // If there's no overlap
        if (startOverlap > endOverlap) {//if the start of the overlap is after the end of the overlap, it means there is no overlap
            return 0;
        }

        return endOverlap - startOverlap + 1; // +1 to include both start and end days
    }

    private int convertToDayOfYear(String date, int[] daysInMonth) {
        String[] parts = date.split("-");
        int day = Integer.parseInt(parts[2]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[0]);

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            daysInMonth[1] = 29;
        }

        for (int i = 0; i < month - 1; i++) {
            day += daysInMonth[i];
        }

        return day;
    }
    public static void main(String[] args) {
        CountDaysSpentTogether cdst = new CountDaysSpentTogether();
        String arriveAlice = "2023-03-01";
        String leaveAlice = "2023-03-10";
        String arriveBob = "2023-03-05";
        String leaveBob = "2023-03-15";
        int result = cdst.countDaysTogether(arriveAlice, leaveAlice, arriveBob, leaveBob);
        System.out.println(result); // Output: 6
    }
}

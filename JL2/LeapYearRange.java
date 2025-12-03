class LeapYearRange {
public static void main(String[] args) {
int year = 2024;
int start = 2000, end = 2030;
boolean isLeap = (year % 400 == 0) || (year % 4 == 0
&& year % 100 != 0);
boolean inRange = (year >= start && year <= end);
if (isLeap && inRange)
System.out.println(year + " is a Leap Year and within range.");
else
System.out.println(year + " does not satisfy both conditions.");
}
}   
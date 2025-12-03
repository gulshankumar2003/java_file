class StudentMarksJagged {
public static void main(String[] args) {
int[][] marks = new int[3][];
marks[0] = new int[]{85, 90}; // Student 1 (2 subjects)
marks[1] = new int[]{75, 80, 95}; // Student 2 (3 subjects)
marks[2] = new int[]{60, 70, 65, 88}; // Student 3 (4 subjects)
System.out.println("Students Marks:");
for (int i = 0; i < marks.length; i++) {
System.out.print("Student " + (i+1) + ": ");
for (int mark : marks[i]) {
System.out.print(mark + " ");
}
System.out.println();
}
}
}
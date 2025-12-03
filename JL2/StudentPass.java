class StudentPass {
    public static void main(String[] args) {
        int theory = 45;
        int practical = 40;
        int total = (theory + practical) / 2;
        if ((theory >= 40 && practical >= 50) || total >= 50)
            System.out.println("Student Passed");
        else
            System.out.println("Student Failed");
    }
}
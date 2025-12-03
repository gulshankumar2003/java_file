class Counter {
static int count = 0;
Counter() {
count++;

}
void show() {
System.out.println("Objects created: " + count);
}
public static void main(String[] args) {
Counter c1 = new Counter();
Counter c2 = new Counter();
Counter c3 = new Counter();
c1.show();
}
}
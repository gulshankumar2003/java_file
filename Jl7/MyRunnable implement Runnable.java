class MyRunnable implement Runnable{
    public void run(){
        System.out.println("Thread is running");
}
}

classRunnableDemo{
    public static void main(String args[]){
        MyRunnable m1=new MyRunnable();
        Thread t1=new Thread(new MyRunnable());
        t1.start();
    }
}
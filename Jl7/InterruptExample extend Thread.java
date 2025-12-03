class InterruptExample extend Thread{
    public void run(){
        try{
            Thread.sleep(5000);
        }catch(InterruptedException e){
            System.out.println("Thread Interrupted");
        }
    }
    public static void main(String args[]){
        InterruptExample t1=new InterruptExample();
        t1.start();
        t1.interrupt();
    }
}
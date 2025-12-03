class DaemonThredDemo extends Thread{
    public void run(){
        if(isDaemon()){
            System.out.println("Daemon Thread");
        }else{
            System.out.println("User Thread");
        }
}
    public static void main(String[] args){
        DaemonThredDemo t1=new DaemonThredDemo();
        t1.setDaemon(true);
        t1.start();
    }
}
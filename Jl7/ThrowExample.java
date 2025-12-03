class ThrowExample{
    static void check(int num)throws ArithmeticException{
        if(num<10){
            throw new ArithmeticException("Negative Number");
}
public static void main(String args[]){
    try{
        check(-5);
    }catch(ArithmeticException e){
        System.out.println("e.getMessage()");
    }
}
}
}
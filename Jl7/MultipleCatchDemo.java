class MultipleCatchDemo{
    public static void main(String args[]){
        try{
            int a[]=new int[3];
            a[5]=10/0;
        }
        catch(ArithmeticException e){
            System.out.println("Arithmetic Exception");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Exception");
        }
        System.out.println("Array Index Exception");
    
    }
}
class inner {
    int value = 20;
    class shakeeb{
        void Display (){

        System.out.println("INNERVALUE IS"+" "+value);
        }
    }
public static void main(String[] args) {
    inner inn = new inner();
    inner.shakeeb out = inn.new shakeeb();
    out.Display(); 
    }
}



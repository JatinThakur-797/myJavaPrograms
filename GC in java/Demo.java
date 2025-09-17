public class Demo {
    public static void main(String[] args) {
        Demo d = new Demo();
        d = null; // eligible for garbage collection
        System.gc(); // request GC
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Main ends");
    }

    @Override
    protected void finalize() {
        System.out.println("Finalize method called");
    }
}

package TestAtomicInteger1p;

import java.util.concurrent.atomic.AtomicInteger;

class TestAtomicInteger1p{
    public static void main(String[] args) throws InterruptedException {
        CountProblem pt =new CountProblem();
        Thread t1=new Thread(pt, "t1");
        Thread t2=new Thread(pt, "t2");
        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.print("Count="+pt.getCount());

    }
}

class CountProblem implements Runnable {

    private static AtomicInteger count =  new AtomicInteger();

    @Override
    public void run() {
        for(int i=0;i<5;i++){
            processSomething(i);
            count.incrementAndGet();
        }
    }

    public AtomicInteger getCount() {
        return this.count;
    }
   public  void processSomething(int i){
        try{
            Thread.sleep(i*200);
        }catch(InterruptedException e){
            e.printStackTrace();
        }

   }
}

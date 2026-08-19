package demo;



class DemoTest8 implements Runnable { 
public
    void run() 
    { 
        System.out.println("Run"); 
    }

  synchronized void print(Thread t) throws InterruptedException 
{ 
    System.out.println("print called"+t.getName());
    Thread.sleep(2);
} 

public static void main(String[] args) throws InterruptedException 
    { DemoTest8 r=new DemoTest8();
        Thread t1 = new Thread(r); 
        Thread t2 = new Thread(r); 
        t1.setName("thread1");
        t2.setName("thread2");
        t1.start();
        t2.start();
        r.print(t1);
        
        r.print(t2);
    } 
}

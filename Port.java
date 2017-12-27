import java.util.*;

public class Port<T> {
  int nextId= 0;
  int served= 0;

  List<T> msgList= new ArrayList<T>();
  int maxsize;

  public Port() { 
    this(100); 
  }

  public Port(int maxsize) {
    this.maxsize= maxsize;
  }

  public synchronized T receive() {
    try {
      while (msgList.isEmpty())
        wait();
      notifyAll();
      return msgList.remove(0);
    }
    catch (InterruptedException excp) {
      return null;
    }
  }

  public synchronized T receive(long delay) {
    try {
      long ini= System.currentTimeMillis();
      long elapsed= 0;
      while (msgList.isEmpty() && elapsed<delay) {
        wait(delay-elapsed);
        elapsed= System.currentTimeMillis()-ini;
      }
      if (msgList.isEmpty())
        return null;
      else {
        notifyAll();
        return msgList.remove(0);
      }
    }
    catch (InterruptedException excp) {
      return null;
    }
  }

  public void send(ArrayList<T> msg) {
    submit(msg);
    waitReply(msg);
  }

  public synchronized void submit(ArrayList<T> msg) {
    try {
      int id= nextId++;
      while (id>served || msgList.size()>=maxsize)
        wait();
      served++;
      msgList.add(msg.get);
      //msg.isReplied= false;
      notifyAll();
    }
    catch (InterruptedException excp) {
    }
  }

  public void waitReply(ArrayList<T> msg) {
    try {
      synchronized (msg) {
        
//      while (!msg.isReplied)

        while (msg!=null)

          msg.wait();
      }
    }
    catch (InterruptedException excp) {
    }
  }

  public void reply(ArrayList<T> msg) {
    synchronized (msg) {
      //msg.isReplied= true;
      
      msg.notifyAll();
    }
  }
}

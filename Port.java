import java.util.*;

public class Port<T> {
  int nextId= 0;
  int served= 0;
  List<T> msgList= new ArrayList<T>();
  int maxsize;

  int temp=0;
  boolean estado =false;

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

  public void sendOne(T msg) {
    submitOne(msg);
    waitReplyOne(msg);
  }

  public void sendTwo(T msg) {
    submitTwo(msg);
    waitReplyTwo(msg);
  }

  public synchronized void submitOne(T msg) {
    try {
      int id= nextId++;
      while (id>served || msgList.size()>=maxsize||estado!=false)
        wait();
      estado=true;
      served++;
      msgList.add(msg);
      //msg.isReplied= false;
      notifyAll();
    }
    catch (InterruptedException excp) {
    }
  }

  public synchronized void submitTwo(T msg) {
    try {
      int id= nextId++;
      while (id>served || msgList.size()>=maxsize||estado!=true)
        wait();
      estado=false;
      served++;
      msgList.add(msg);
      //msg.isReplied= false;
      notifyAll();
    }
    catch (InterruptedException excp) {
    }
  }

  public void waitReplyOne(T msg) {
    try {
      synchronized (msg) {
        while (msg!=null)
          msg.wait();
      }
    }
    catch (InterruptedException excp) {
    }
  }

  public void waitReplyTwo(T msg) {
    try {
      synchronized (msg) {
        while (msg!=null)
          msg.wait();
      }
    }
    catch (InterruptedException excp) {
    }
  }

  public void reply(T msg) {
    synchronized (msg) {
      //msg.isReplied= true;
      
      msg.notifyAll();
    }
  }
}

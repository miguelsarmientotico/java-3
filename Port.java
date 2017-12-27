import java.util.*;

public class Port<T extends Comparable<T>> {
  int nextId= 0;
  int served= 0;
  List<T> msgList= new ArrayList<T>();
  int maxsize;

  T msg1;
  T msg2;
 
  public Port() { 
    this(100); 
  }

  public Port(int maxsize) {
    this.maxsize= maxsize;
  }

  public synchronized ArrayList<T> receive() {
    try {
      while (msgList.isEmpty())
        wait();
      notifyAll();
      return (ArrayList<T>)msgList;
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
    msg1=msg;
    submitOne(msg);
    //waitReplyOne(msg);
    return;
  }

  public void sendTwo(T msg) {
    msg2=msg;
    submitTwo(msg);
    //waitReplyTwo(msg);
    return;
  }

  public synchronized void submitOne(T msg) {
    try {
      int id= nextId++;
      boolean res=true;
      while (id>served || msgList.size()>=maxsize||res){
        wait(1000);
        if(msg1.compareTo(msg2)==-1){
          res=false;
        }
      }
      served++;
      msgList.add(msg1);
      //msg.isReplied= false;
      msg=null;
      notifyAll();
    }
    catch (InterruptedException excp) {
    }
  }

  public synchronized void submitTwo(T msg) {
    try {
      int id= nextId++;
      boolean res=true;
      while (id>served || msgList.size()>=maxsize){
        wait(1000);
        if(msg1.compareTo(msg2)==1){
          res=false;
        }
      }
      served++;
      msgList.add(msg2);
      //msg.isReplied= false;
      notifyAll();
      msg=null;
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

  public synchronized void reply() {
    msgList=new ArrayList<T>();
    notifyAll();
  }
}

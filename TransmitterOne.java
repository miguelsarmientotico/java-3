import java.util.*;
class TransmitterOne<T extends Comparable<T>> extends Thread{
  private Port<T> p;
  private Stack<T> dato;
  public TransmitterOne(Port<T> p,Stack<T> dato){ 
    this.p = p; 
    this.dato=dato;
  }
  public void run(){
    try{
      while(!dato.empty()){
        p.sendOne(dato.pop());
      }
    }
    catch(Exception e){}
  }
}

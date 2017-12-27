import java.util.*;
class TransmitterTwo<T extends Comparable<T>> extends Thread{
  private Port<T> p;
  private Stack<T> dato;
  public TransmitterTwo(Port<T> p, Stack<T> dato){ 
    this.p = p;
    this.dato=dato;
  }
  public void run(){
    try{
      while(!dato.empty()){
        p.sendTwo(dato.pop());  
      }
    }
    catch(Exception e){}
  }
}

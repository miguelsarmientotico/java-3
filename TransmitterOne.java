import java.util.*;
class TransmitterOne<T> extends Thread{
  private Port<T> p;
  private Stack<T> dato;
  public TransmitterOne(Port<T> p,Stack<T> dato){ 
    this.p = p; 
    this.dato=dato;
  }
  public void run(){
    while(!dato.empty()){
      p.send(dato.pop());
    }
  }
}

import java.util.*;
class Receiver<T extends Comparable<T>> extends Thread{
  private Port<T> p;
  private ArrayList<T> dato;
  public Receiver(Port<T> p){ 
    this.p = p; 
    dato =new ArrayList<T>();
  }
  public void run(){
    try{
      dato.addAll(p.receive());
      System.out.println(dato);
      assert(dato.get(0)<dato.get(1));
      assert(dato.get(1)<dato.get(2));
      assert(dato.get(2)<dato.get(3));
      assert(dato.get(3)<dato.get(4));
      assert(dato.get(4)<dato.get(5));
      p.reply();
    }
    catch(Exception e){
    
    }
  }
}

import java.util.*;
class TransmitterOne<T> extends Thread{
  private Port<T> p;
  private ArrayList<T> dato;
  public TransmitterOne(Port<T> p,ArrayList<T> dato){ 
    this.p = p; 
    this.dato=dato;
  }
  public void run(){
    System.out.println("Enviando el numero");
    p.send(dato);
    System.out.println("Numero enviado, sigo con mi vida!");
  }
}

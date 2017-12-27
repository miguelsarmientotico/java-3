import java.util.*;
class TransmitterTwo<T> extends Thread{
  private Port<T> p;
  private ArrayList<T> dato;
  public TransmitterTwo(Port<T> p, ArrayList<T> dato){ 
    this.p = p;
    this.dato=dato;
  }
  public void run(){
    System.out.println("Enviando el mensaje");
    p.send(dato);
    System.out.println("Mensaje enviado, sigo con mi vida!");
  }
}

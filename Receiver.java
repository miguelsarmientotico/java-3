class Receiver<T> extends Thread{
  private Port<T> p;
  private ArrayList<T> dato;
  public Receiver(Port<T> p){ 
    this.p = p; 
    dato =new ArrayList<T>();
  }
  public void run(){
    System.out.println("Esperando recibir un Numero");
    ArrayList<T> dato = p.receive();
    System.out.println("Numero recibido");
    p.reply(dato);
  }
}

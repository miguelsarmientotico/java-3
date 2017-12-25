class Receiver<T> extends Thread{
  private Port<T> p;
  public Receiver(Port<T> p){ 
    this.p = p; 
  }
  public void run(){
    System.out.println("Esperando recibir un Numero");
    T m = p.receive();
    System.out.println("Numero recibido");
    p.reply(m);
  }
}

class TransmitterTwo<T> extends Thread{
  private Port<T> p;
  public Transmitter(Port<T> p){ 
    this.p = p; 
  }
  public void run(){
    Integer num = new Integer();
    System.out.println("Enviando el mensaje");
    p.send(num);
    System.out.println("Mensaje enviado, sigo con mi vida!");
  }
}

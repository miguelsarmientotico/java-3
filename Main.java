class Main{
  public static void main(String[] args){
    
    Port<Integer> p = new Port<Integer>();
    TransmitterOne<Integer> t1 = new TransmitterOne<Integer>(p);
    TransmitterTwo<Integer> t2 = new TransmitterTwo<Integer>(p);
    Receiver<Integer> r = new Receiver<Integer>(p);

    t1.start();
    t2.start();
    r.start();

  }
}

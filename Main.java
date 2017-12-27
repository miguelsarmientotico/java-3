import java.util.*;

public class Main{
  public static void main(String[] args){
    Stack<Integer> n1=new Stack<Integer>();
    Stack<Integer> n2=new Stack<Integer>();
    n1.push(5);
    n1.push(3);
    n1.push(1);
    n2.push(6);
    n2.push(4);
    n2.push(2);
    Port<Integer> p = new Port<Integer>();
    TransmitterOne<Integer> t1 = new TransmitterOne<Integer>(p,n1);
    TransmitterTwo<Integer> t2 = new TransmitterTwo<Integer>(p,n2);
    Receiver<Integer> r = new Receiver<Integer>(p);

    t1.start();
    t2.start();
    r.start();

  }
}

public interface IQueue<T> {
    //definimos lo metoods que son abstractos 
    T poll();//poll te da el primero y lo quita
    void offer(T data);
    T peek();
    void print();
    boolean isEmpty();
    int size();
}

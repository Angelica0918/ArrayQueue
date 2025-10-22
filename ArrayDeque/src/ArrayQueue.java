public class ArrayQueue<T> implements IQueue<T> {
    private Object[] data;
    private int front;//saber quien va al frente de la fila 
    private int rear;//saber en que posicion va el siguiente
    private int size;

    //private static final int ARR_TAM=10;

    public ArrayQueue(){
        this(10);
    }
    public ArrayQueue(int tam){
        this.data=new Object[tam];
        this.front=0;
        this.rear=0;
        this.size=0;
    }
    @SuppressWarnings("unchecked")
    @Override
    public T poll() {
    if (isEmpty()) {
        System.out.println("La queue esta vacia ");
        return null;
    }
    T result = (T) data[front];//elemento a retirar
    data[front]=null;//limpiamos elemnto en la posicion de front
    front=(front+1)%data.length;//calculamos el nuevo frente
    //ahora el que era segunto llegue al primero
    size--;//reducimos el tamaño
    return result;//devolver elemento eliminado
    
    }

    @Override
    public void offer(T element) {
    //validar si el arreglo esta lleno, lo vamos a incrementar 
    //la posicion donde se va  aponer el elemento 
    this.data[rear]=element;//agrega un nuevo elemento en rear(posicionb)
      
    this.rear=(rear+1) % data.length;//calculo de rear,si llega al final, se reinicia a 0
    //esto hace que el arreglo sea circular

    this.size++;
    
    }

    @SuppressWarnings("unchecked")
    @Override
    public T peek() {
     if (isEmpty()) {
        System.out.println("La queue esta vacia");
        return null;
     }   
     return (T) data[front];
    }

    @Override
    public void print() {
       StringBuilder sb=new StringBuilder();
       //no crea nuevas instancias , las va modificando  , porque no sabes cual es su tamaño 
       sb.append("[");
       for(int i=0;i<size; i++){
        sb.append( data[ ( front+i)%data.length]);
        //comenzamos desde el frente 
        sb.append("-->");
       }
       sb.append("]");
       System.out.println(sb.toString());

    }

    @Override
    public boolean isEmpty() {
       if ( this.size==0) {
        return true;
       }
       return false;
    } 

    @Override
    public int size() {
       return this.size;
    }

}

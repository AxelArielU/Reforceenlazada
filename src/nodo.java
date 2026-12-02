import org.w3c.dom.Node;

public class nodo {

    public int data;
    public nodo next;

    //fabrica de nodos
    public nodo(int data){
        this.data=data;
        this.next=null;
    }

}

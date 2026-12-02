public class simpleList {

    public nodo head;

    public simpleList() {
        head = null;
    }

    public void insertatstart(int data) {
        nodo newnodo = new nodo(data);
        newnodo.next = head; //null
        this.head = newnodo;
    }

    public void showList() {

        nodo aux = this.head;

        while (aux != null) {
            System.out.print(aux.data + " ");
            aux = aux.next;
        }
        System.out.println("-------------");
    }

    public void insertatLast(int data) {
        nodo newnodo = new nodo(data);// se crea un nodo suelto
        if (head == null) { //oye, hay alguien formado?
            head = newnodo; //no hay nadie formado, tu eres el primero
        } else {
            //ya hay alguien formado, vamos a encontrar el ultimo nodo
            nodo aux = head; //encontramos al primer sujeto y desde ahi comenzamos a recorrer
            while (aux.next != null) {
                aux = aux.next;
            }
            aux.next = newnodo;
        }
    }

    //Ejercicio 1
    public int contar() {
        int contador = 0;
        nodo aux = this.head;

        while (aux != null) {
            contador++;
            aux = aux.next;
        }
        return contador;
    }

    //Ejercicio 2
    public boolean buscar(int data) {
        nodo aux = this.head;
        while (aux != null) {
            if (aux.data == data) {
                return true;
            }
            aux = aux.next;
        }
        return false;
    }


    //ejercicio 3
    public int mayor() {
        nodo aux = this.head;
        int mayor = aux.data;

        while (aux != null) {

            if (aux.data > mayor) {
                mayor = aux.data;
            }

            aux = aux.next;
        }

        return mayor;
    }
}
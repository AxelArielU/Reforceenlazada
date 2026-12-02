public class simple {

    public static void main(String[] args){

        nodo n1=new nodo(10);
        nodo n2=new nodo(5);
        nodo n3=new nodo(40);

        n1.next=n2;
        n2.next=n3;

        System.out.println(n1.data);
        System.out.println(n1.next.data);
        System.out.println(n1.next.next.data);

        simpleList list= new simpleList();

        list.insertatstart(10);
        list.insertatstart(5);
        list.insertatstart(40);

        //Numeros indicados del ejercicio 1

        list.insertatLast(7);
        list.insertatLast(14);
        list.insertatLast(21);
        list.insertatLast(28);
        list.insertatLast(35);

        list.insertatstart(30);
        list.insertatstart(20);
        list.insertatstart(10);

        //list.insertatLast(40);

        list.insertatLast(25);
        list.insertatLast(60);
        list.insertatLast(15);
        list.insertatLast(40);

        list.showList();

        //se pone en comentario para separar cada ejercicio y sea mas facil identificar cada ejercicio

        //Ejercicio 1
        System.out.println("Total de Nodos: " + list.contar());

        //Ejercicio 2
       System.out.println("¿El 30 esta?" + list.buscar(30));
       System.out.println("¿El 99 esta?" + list.buscar(99));

        //Ejercicio 3
        System.out.println("El dato Mayor es: " +list.mayor());
    }
}

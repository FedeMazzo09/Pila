public class Test {

    public static void main(String[] args) {
        Pila p = new Pila();
        p.push("A");
        p.push("B");
        p.push("C");
        p.push("D");

        p.stampa();

        System.out.println("Peek: " + p.peek());

        System.out.println("Pop: " + p.pop());
        p.stampa();

        System.out.println("Pop: " + p.pop());
        p.stampa();

        System.out.println("È vuota? " + p.isEmpty());

        p.clear();

        System.out.println("È vuota dopo il clear? " + p.isEmpty());
    }
}
public class Pila extends Lista{

    public void push(String valore) {
        impila(valore);
    }

    public String pop() {
        if (isEmpty())
            return null;

        String valore = lettura(0);
        eliminazione(0);
        return valore;
    }

    public String peek() {
        if (isEmpty()){
            return null;
        }
        String valore = lettura(0);
        return valore;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void clear() {
        head = null;
    }
}
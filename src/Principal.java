public class Principal {

    public static Produto[] estoque;
    public static int fim;

    public static void main(String[] args) {
        estoque = new Produto[10];
        fim = 0;

        enqueue(new Produto(1, "Coca-Cola", 3.50));
        enqueue(new Produto(2, "Doritos", 11.90));
        enqueue(new Produto(3, "Filtro", 25.99));
        print();
        System.out.println("Tem alguem na fila? " + !empty());
        System.out.println("Primeiro " + front());
        System.out.println("Tamanho da fila: " + size());
        System.out.println("MAAH OE, vem pra ca: " + dequeue());
        System.out.println("MAAH OE, vem pra ca: " + dequeue());
        System.out.println("MAAH OE, vem pra ca: " + dequeue());
        System.out.println("MAAH OE, vem pra ca: " + dequeue());
        System.out.println("Tem alguem na fila? " + !empty());

    }

    public static void enqueue(Produto p) {
        estoque[fim] = p;
        fim++;
    }

    public static Produto dequeue() {
        if (!empty()) {
            Produto p = estoque[0];
            for (int i = 0; i < size() - 1; i++) {
                estoque[i] = estoque[i + 1];
            }
            fim--;
            return p;
        }
        return null;
    }

    public static boolean empty() {
        return size() == 0;
    }

    public static int size() {
        return fim;
    }

    public static Produto front() {
        return estoque[0];
    }

    public static void print() {
        for (int i = 0; i < size(); i++) {
            System.out.println(estoque[i]);
        }
    }
}

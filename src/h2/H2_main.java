package h2;

public class H2_main {
    public static void main(String[] args) {

        SimpleList myList = new SimpleList();

        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);

        myList.insertAfter(45, 4); // nach erstem 45

        myList.delete(45); // löscht das erste 45

        // Ausgabe zum Testen
        Node cur = myList.getFirst();
        while (cur != null) {
            System.out.print(cur.value + " ");
            cur = cur.next;
        }
    }
}

package PERTEMUAN12.QueueDinamis;

import java.util.LinkedList;

public class Queue {
    private LinkedList<Object> antrian;

    // Konstruktor untuk membuat queue baru
    public Queue() {
        antrian = new LinkedList<>();
    }

    // Metode untuk menambahkan item ke dalam queue
    public boolean enqueue(Object item) {
        antrian.addLast(item);
        return true;
    }

    // Metode untuk menghapus dan mengembalikan item dari depan queue
    public Object dequeue() {
        // Jika queue kosong, kembalikan null
        if (isEmpty()) {
            return null;
        }
        // Hapus dan kembalikan item dari depan queue
        return antrian.removeFirst();
    }

    // Metode untuk mengembalikan ukuran queue
    public int size() {
        return antrian.size();
    }

    // Metode untuk memeriksa apakah queue kosong
    public boolean isEmpty() {
        return antrian.isEmpty();
    }
}

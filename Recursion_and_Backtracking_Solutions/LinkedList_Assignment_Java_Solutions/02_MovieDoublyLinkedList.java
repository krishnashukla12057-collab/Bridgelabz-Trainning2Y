public class MovieDoublyLinkedList {
    static class Movie {
        String title, director;
        int year;
        double rating;
        Movie prev, next;
        Movie(String t, String d, int y, double r) {
            title=t; director=d; year=y; rating=r;
        }
        public String toString() {
            return title + " | " + director + " | " + year + " | Rating: " + rating;
        }
    }

    Movie head, tail;

    void addAtBeginning(String t, String d, int y, double r) {
        Movie n = new Movie(t,d,y,r);
        if (head == null) head = tail = n;
        else { n.next=head; head.prev=n; head=n; }
    }

    void addAtEnd(String t, String d, int y, double r) {
        Movie n = new Movie(t,d,y,r);
        if (tail == null) head = tail = n;
        else { tail.next=n; n.prev=tail; tail=n; }
    }

    void addAtPosition(int pos, String t, String d, int y, double r) {
        if (pos < 1) throw new IllegalArgumentException("Position starts from 1");
        if (pos == 1) { addAtBeginning(t,d,y,r); return; }
        Movie cur=head;
        for (int i=1; cur != null && i<pos-1; i++) cur=cur.next;
        if (cur == null) throw new IndexOutOfBoundsException("Invalid position");
        if (cur == tail) { addAtEnd(t,d,y,r); return; }
        Movie n=new Movie(t,d,y,r);
        n.next=cur.next; n.prev=cur; cur.next.prev=n; cur.next=n;
    }

    boolean remove(String title) {
        Movie cur=head;
        while (cur != null && !cur.title.equalsIgnoreCase(title)) cur=cur.next;
        if (cur == null) return false;
        if (cur.prev != null) cur.prev.next=cur.next; else head=cur.next;
        if (cur.next != null) cur.next.prev=cur.prev; else tail=cur.prev;
        return true;
    }

    void searchByDirector(String director) {
        for (Movie cur=head; cur != null; cur=cur.next)
            if (cur.director.equalsIgnoreCase(director)) System.out.println(cur);
    }

    void searchByRating(double rating) {
        for (Movie cur=head; cur != null; cur=cur.next)
            if (Double.compare(cur.rating,rating)==0) System.out.println(cur);
    }

    boolean updateRating(String title, double rating) {
        for (Movie cur=head; cur != null; cur=cur.next)
            if (cur.title.equalsIgnoreCase(title)) { cur.rating=rating; return true; }
        return false;
    }

    void displayForward() {
        for (Movie cur=head; cur != null; cur=cur.next) System.out.println(cur);
    }

    void displayReverse() {
        for (Movie cur=tail; cur != null; cur=cur.prev) System.out.println(cur);
    }

    public static void main(String[] args) {
        MovieDoublyLinkedList list=new MovieDoublyLinkedList();
        list.addAtEnd("3 Idiots","Rajkumar Hirani",2009,8.4);
        list.addAtBeginning("Dangal","Nitesh Tiwari",2016,8.3);
        list.addAtPosition(2,"Drishyam","Nishikant Kamat",2015,8.2);
        System.out.println("Forward:"); list.displayForward();
        System.out.println("Reverse:"); list.displayReverse();
        list.updateRating("Drishyam",8.5);
        list.remove("Dangal");
    }
}

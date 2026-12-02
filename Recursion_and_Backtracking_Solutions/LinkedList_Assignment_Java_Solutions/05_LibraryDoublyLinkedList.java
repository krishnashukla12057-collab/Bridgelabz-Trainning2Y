public class LibraryDoublyLinkedList {
    static class Book {
        String title,author,genre; int id; boolean available;
        Book prev,next;
        Book(String t,String a,String g,int id,boolean available) {
            title=t;author=a;genre=g;this.id=id;this.available=available;
        }
        public String toString() {
            return "ID: "+id+", "+title+" by "+author+", Genre: "+genre+
                   ", Available: "+available;
        }
    }
    Book head,tail; int size;

    void addAtBeginning(String t,String a,String g,int id,boolean av) {
        Book n=new Book(t,a,g,id,av);
        if(head==null)head=tail=n;
        else{n.next=head;head.prev=n;head=n;}size++;
    }
    void addAtEnd(String t,String a,String g,int id,boolean av) {
        Book n=new Book(t,a,g,id,av);
        if(tail==null)head=tail=n;
        else{tail.next=n;n.prev=tail;tail=n;}size++;
    }
    void addAtPosition(int pos,String t,String a,String g,int id,boolean av) {
        if(pos<1||pos>size+1)throw new IndexOutOfBoundsException("Invalid position");
        if(pos==1){addAtBeginning(t,a,g,id,av);return;}
        if(pos==size+1){addAtEnd(t,a,g,id,av);return;}
        Book c=head;for(int i=1;i<pos;i++)c=c.next;
        Book n=new Book(t,a,g,id,av);
        n.prev=c.prev;n.next=c;c.prev.next=n;c.prev=n;size++;
    }
    boolean remove(int id) {
        for(Book c=head;c!=null;c=c.next)if(c.id==id){
            if(c.prev!=null)c.prev.next=c.next;else head=c.next;
            if(c.next!=null)c.next.prev=c.prev;else tail=c.prev;
            size--;return true;
        }return false;
    }
    void search(String value) {
        for(Book c=head;c!=null;c=c.next)
            if(c.title.equalsIgnoreCase(value)||c.author.equalsIgnoreCase(value))
                System.out.println(c);
    }
    boolean updateAvailability(int id,boolean status) {
        for(Book c=head;c!=null;c=c.next)if(c.id==id){c.available=status;return true;}
        return false;
    }
    void displayForward(){for(Book c=head;c!=null;c=c.next)System.out.println(c);}
    void displayReverse(){for(Book c=tail;c!=null;c=c.prev)System.out.println(c);}
    int count(){return size;}

    public static void main(String[] args) {
        LibraryDoublyLinkedList lib=new LibraryDoublyLinkedList();
        lib.addAtEnd("Wings of Fire","A.P.J. Abdul Kalam","Autobiography",1,true);
        lib.addAtBeginning("The Alchemist","Paulo Coelho","Fiction",2,true);
        lib.addAtPosition(2,"Atomic Habits","James Clear","Self-help",3,false);
        System.out.println("Forward:");lib.displayForward();
        System.out.println("Reverse:");lib.displayReverse();
        lib.updateAvailability(3,true);
        System.out.println("Total books: "+lib.count());
    }
}

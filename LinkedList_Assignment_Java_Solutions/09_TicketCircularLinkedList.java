public class TicketCircularLinkedList {
    static class Ticket {
        int id,seat;String customer,movie,bookingTime;Ticket next;
        Ticket(int id,String customer,String movie,int seat,String time) {
            this.id=id;this.customer=customer;this.movie=movie;this.seat=seat;bookingTime=time;
        }
        public String toString() {
            return "Ticket ID: "+id+", Customer: "+customer+", Movie: "+movie+
                   ", Seat: "+seat+", Booking Time: "+bookingTime;
        }
    }
    Ticket head,tail;int size;

    void add(int id,String customer,String movie,int seat,String time) {
        Ticket n=new Ticket(id,customer,movie,seat,time);
        if(head==null)head=tail=n;
        else{tail.next=n;tail=n;}
        tail.next=head;size++;
    }
    boolean remove(int id) {
        if(head==null)return false;
        Ticket prev=tail,cur=head;
        do{
            if(cur.id==id){
                if(cur==head&&cur==tail)head=tail=null;
                else{
                    prev.next=cur.next;
                    if(cur==head)head=cur.next;
                    if(cur==tail)tail=prev;
                    tail.next=head;
                }
                size--;return true;
            }
            prev=cur;cur=cur.next;
        }while(cur!=head);
        return false;
    }
    void display() {
        if(head==null){System.out.println("No booked tickets");return;}
        Ticket c=head;do{System.out.println(c);c=c.next;}while(c!=head);
    }
    void search(String value) {
        if(head==null)return;
        Ticket c=head;
        do{
            if(c.customer.equalsIgnoreCase(value)||c.movie.equalsIgnoreCase(value))
                System.out.println(c);
            c=c.next;
        }while(c!=head);
    }
    int count(){return size;}

    public static void main(String[] args) {
        TicketCircularLinkedList system=new TicketCircularLinkedList();
        system.add(501,"Aman","Dune",12,"2026-12-02 10:30");
        system.add(502,"Riya","Interstellar",8,"2026-12-02 10:45");
        system.add(503,"Karan","Dune",13,"2026-12-02 11:00");
        system.display();
        System.out.println("Search Dune:");system.search("Dune");
        system.remove(502);
        System.out.println("Booked tickets: "+system.count());
        system.display();
    }
}

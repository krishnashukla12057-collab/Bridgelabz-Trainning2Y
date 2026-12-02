public class TaskCircularLinkedList {
    static class Task {
        int id, priority;
        String name, dueDate;
        Task next;
        Task(int id,String name,int priority,String dueDate) {
            this.id=id; this.name=name; this.priority=priority; this.dueDate=dueDate;
        }
        public String toString() {
            return "ID: "+id+", Task: "+name+", Priority: "+priority+", Due: "+dueDate;
        }
    }

    Task head, tail, current;
    int size;

    void addAtEnd(int id,String name,int priority,String due) {
        Task n=new Task(id,name,priority,due);
        if (head==null) head=tail=n;
        else { tail.next=n; tail=n; }
        tail.next=head; size++;
        if (current==null) current=head;
    }

    void addAtBeginning(int id,String name,int priority,String due) {
        Task n=new Task(id,name,priority,due);
        if (head==null) head=tail=n;
        else { n.next=head; head=n; tail.next=head; }
        size++; if (current==null) current=head;
    }

    void addAtPosition(int pos,int id,String name,int priority,String due) {
        if(pos<1 || pos>size+1) throw new IndexOutOfBoundsException("Invalid position");
        if(pos==1) { addAtBeginning(id,name,priority,due); return; }
        if(pos==size+1) { addAtEnd(id,name,priority,due); return; }
        Task cur=head;
        for(int i=1;i<pos-1;i++) cur=cur.next;
        Task n=new Task(id,name,priority,due);
        n.next=cur.next; cur.next=n; size++;
    }

    boolean remove(int id) {
        if(head==null) return false;
        Task prev=tail, cur=head;
        do {
            if(cur.id==id) {
                if(cur==head && cur==tail) head=tail=current=null;
                else {
                    prev.next=cur.next;
                    if(cur==head) head=cur.next;
                    if(cur==tail) tail=prev;
                    tail.next=head;
                    if(current==cur) current=cur.next;
                }
                size--; return true;
            }
            prev=cur; cur=cur.next;
        } while(cur!=head);
        return false;
    }

    Task viewCurrentAndMoveNext() {
        if(current==null) return null;
        Task result=current; current=current.next; return result;
    }

    void display() {
        if(head==null) { System.out.println("List is empty"); return; }
        Task cur=head;
        do { System.out.println(cur); cur=cur.next; } while(cur!=head);
    }

    void searchByPriority(int priority) {
        if(head==null) return;
        Task cur=head;
        do { if(cur.priority==priority) System.out.println(cur); cur=cur.next; }
        while(cur!=head);
    }

    public static void main(String[] args) {
        TaskCircularLinkedList list=new TaskCircularLinkedList();
        list.addAtEnd(1,"Assignment",1,"2026-12-05");
        list.addAtBeginning(2,"Revision",2,"2026-12-04");
        list.addAtPosition(2,3,"Practice",1,"2026-12-06");
        list.display();
        System.out.println("Current task: "+list.viewCurrentAndMoveNext());
        System.out.println("Next task: "+list.viewCurrentAndMoveNext());
        list.remove(3);
    }
}

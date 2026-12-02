public class InventorySinglyLinkedList {
    static class Item {
        String name; int id, quantity; double price; Item next;
        Item(String n,int id,int q,double p) { name=n; this.id=id; quantity=q; price=p; }
        public String toString() {
            return "ID: "+id+", Name: "+name+", Qty: "+quantity+", Price: "+price;
        }
    }

    Item head;

    void addAtBeginning(String n,int id,int q,double p) {
        Item x=new Item(n,id,q,p); x.next=head; head=x;
    }
    void addAtEnd(String n,int id,int q,double p) {
        Item x=new Item(n,id,q,p);
        if(head==null) { head=x; return; }
        Item c=head; while(c.next!=null)c=c.next; c.next=x;
    }
    void addAtPosition(int pos,String n,int id,int q,double p) {
        if(pos<1) throw new IllegalArgumentException("Position starts from 1");
        if(pos==1) { addAtBeginning(n,id,q,p); return; }
        Item c=head; for(int i=1;c!=null && i<pos-1;i++)c=c.next;
        if(c==null)throw new IndexOutOfBoundsException("Invalid position");
        Item x=new Item(n,id,q,p); x.next=c.next;c.next=x;
    }
    boolean remove(int id) {
        if(head==null)return false;
        if(head.id==id){head=head.next;return true;}
        Item c=head;while(c.next!=null && c.next.id!=id)c=c.next;
        if(c.next==null)return false;c.next=c.next.next;return true;
    }
    boolean updateQuantity(int id,int quantity) {
        Item x=searchById(id);if(x==null)return false;x.quantity=quantity;return true;
    }
    Item searchById(int id) {
        for(Item c=head;c!=null;c=c.next)if(c.id==id)return c;return null;
    }
    void searchByName(String name) {
        for(Item c=head;c!=null;c=c.next)if(c.name.equalsIgnoreCase(name))System.out.println(c);
    }
    double totalValue() {
        double total=0;for(Item c=head;c!=null;c=c.next)total+=c.price*c.quantity;return total;
    }
    void sort(String field,boolean ascending) {
        for(Item i=head;i!=null;i=i.next)
            for(Item j=i.next;j!=null;j=j.next) {
                int cmp=field.equalsIgnoreCase("price")
                    ? Double.compare(i.price,j.price) : i.name.compareToIgnoreCase(j.name);
                if((ascending && cmp>0)||(!ascending && cmp<0)) {
                    String name=i.name;i.name=j.name;j.name=name;
                    int id=i.id;i.id=j.id;j.id=id;
                    int q=i.quantity;i.quantity=j.quantity;j.quantity=q;
                    double p=i.price;i.price=j.price;j.price=p;
                }
            }
    }
    void display() { for(Item c=head;c!=null;c=c.next)System.out.println(c); }

    public static void main(String[] args) {
        InventorySinglyLinkedList list=new InventorySinglyLinkedList();
        list.addAtEnd("Mouse",1,10,450);
        list.addAtBeginning("Keyboard",2,5,900);
        list.addAtPosition(2,"Monitor",3,2,7000);
        list.display();
        System.out.println("Inventory value: "+list.totalValue());
        list.updateQuantity(1,12);
        list.sort("price",true);
        System.out.println("Sorted by price:");list.display();
    }
}

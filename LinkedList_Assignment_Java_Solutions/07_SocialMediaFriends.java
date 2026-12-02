import java.util.*;

public class SocialMediaFriends {
    static class User {
        int id,age;String name;Set<Integer> friends=new LinkedHashSet<>();User next;
        User(int id,String name,int age){this.id=id;this.name=name;this.age=age;}
        public String toString(){return id+" | "+name+" | "+age+" | Friends: "+friends;}
    }
    User head;
    void addUser(int id,String name,int age) {
        User n=new User(id,name,age);
        if(head==null){head=n;return;}
        User c=head;while(c.next!=null)c=c.next;c.next=n;
    }
    User findById(int id){for(User c=head;c!=null;c=c.next)if(c.id==id)return c;return null;}
    User findByName(String name){for(User c=head;c!=null;c=c.next)if(c.name.equalsIgnoreCase(name))return c;return null;}
    boolean addFriend(int id1,int id2) {
        User a=findById(id1),b=findById(id2);
        if(a==null||b==null||id1==id2)return false;
        a.friends.add(id2);b.friends.add(id1);return true;
    }
    boolean removeFriend(int id1,int id2) {
        User a=findById(id1),b=findById(id2);
        if(a==null||b==null)return false;
        a.friends.remove(id2);b.friends.remove(id1);return true;
    }
    Set<Integer> mutualFriends(int id1,int id2) {
        User a=findById(id1),b=findById(id2);
        if(a==null||b==null)return Collections.emptySet();
        Set<Integer> result=new LinkedHashSet<>(a.friends);result.retainAll(b.friends);return result;
    }
    void displayFriends(int id) {
        User u=findById(id);if(u==null){System.out.println("User not found");return;}
        for(int friendId:u.friends){User f=findById(friendId);if(f!=null)System.out.println(f.name+" ("+f.id+")");}
    }
    void displayAll(){for(User c=head;c!=null;c=c.next)System.out.println(c);}
    void countFriends(){for(User c=head;c!=null;c=c.next)System.out.println(c.name+": "+c.friends.size());}

    public static void main(String[] args) {
        SocialMediaFriends app=new SocialMediaFriends();
        app.addUser(1,"Aman",20);app.addUser(2,"Riya",21);app.addUser(3,"Karan",20);
        app.addUser(4,"Neha",22);
        app.addFriend(1,2);app.addFriend(1,3);app.addFriend(2,3);app.addFriend(2,4);
        System.out.println("All users:");app.displayAll();
        System.out.println("Mutual friends of 1 and 2: "+app.mutualFriends(1,2));
        System.out.println("Friends of Riya:");app.displayFriends(2);
        app.countFriends();
    }
}

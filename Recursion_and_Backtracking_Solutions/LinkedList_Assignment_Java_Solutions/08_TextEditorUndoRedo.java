public class TextEditorUndoRedo {
    static class State {
        String text;State prev,next;
        State(String text){this.text=text;}
    }
    State head,current,tail;
    int size,limit;
    TextEditorUndoRedo(int limit) {
        if(limit<1)throw new IllegalArgumentException("Limit must be positive");
        this.limit=limit;head=tail=current=new State("");size=1;
    }
    void perform(String newText) {
        // A new edit discards the redo branch.
        current.next=null;tail=current;
        State n=new State(newText);n.prev=current;current.next=n;current=n;tail=n;size++;
        if(size>limit){head=head.next;head.prev=null;size--;}
    }
    boolean undo(){if(current==head)return false;current=current.prev;return true;}
    boolean redo(){if(current==tail)return false;current=current.next;return true;}
    String getCurrentText(){return current.text;}
    void display(){System.out.println("Current text: "+current.text);}

    public static void main(String[] args) {
        TextEditorUndoRedo editor=new TextEditorUndoRedo(4);
        editor.perform("Hello");
        editor.perform("Hello World");
        editor.perform("Hello World!");
        editor.display();
        editor.undo();editor.display();
        editor.redo();editor.display();
        editor.perform("New text"); // clears redo history
        editor.display();
    }
}

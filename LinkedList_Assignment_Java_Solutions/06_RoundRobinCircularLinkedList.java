import java.util.*;

public class RoundRobinCircularLinkedList {
    static class Process {
        int id, burst, remaining, priority;
        Process next;
        Process(int id,int burst,int priority) {
            this.id=id;this.burst=burst;this.remaining=burst;this.priority=priority;
        }
    }
    Process tail;
    void add(int id,int burst,int priority) {
        Process p=new Process(id,burst,priority);
        if(tail==null){tail=p;p.next=p;}
        else{p.next=tail.next;tail.next=p;tail=p;}
    }
    void displayQueue() {
        if(tail==null){System.out.println("Queue empty");return;}
        Process c=tail.next;
        do{System.out.print("P"+c.id+"("+c.remaining+") ");c=c.next;}while(c!=tail.next);
        System.out.println();
    }
    void simulate(int quantum) {
        if(quantum<=0)throw new IllegalArgumentException("Quantum must be positive");
        if(tail==null)return;
        Map<Integer,Integer> completion=new HashMap<>();
        int time=0;
        Process prev=tail, cur=tail.next;
        while(tail!=null) {
            int run=Math.min(quantum,cur.remaining);
            cur.remaining-=run;time+=run;
            System.out.println("Process P"+cur.id+" runs for "+run+"; time="+time);
            if(cur.remaining==0) {
                completion.put(cur.id,time);
                if(cur==cur.next){tail=null;break;}
                prev.next=cur.next;
                if(cur==tail)tail=prev;
                cur=prev.next;
            } else {
                prev=cur;cur=cur.next;
            }
            displayQueue();
        }
        // Completion time - burst time gives turnaround; waiting = turnaround - burst.
        // For this non-arrival-time example, every process arrives at time 0.
        double totalTurn=0,totalWait=0;
        System.out.println("PID  Burst  Completion  Turnaround  Waiting");
        // Store original burst times from completion data is needed; this example keeps them below.
        for(Map.Entry<Integer,Integer> e:completion.entrySet()) {
            int original=originalBursts.get(e.getKey());
            int tat=e.getValue(), wait=tat-original;
            totalTurn+=tat;totalWait+=wait;
            System.out.println(e.getKey()+"    "+original+"      "+e.getValue()+"          "+tat+"          "+wait);
        }
        int n=completion.size();
        if(n>0)System.out.println("Average turnaround time: "+(totalTurn/n)+
                                  "\nAverage waiting time: "+(totalWait/n));
    }
    Map<Integer,Integer> originalBursts=new HashMap<>();
    void addProcess(int id,int burst,int priority){add(id,burst,priority);originalBursts.put(id,burst);}

    public static void main(String[] args) {
        RoundRobinCircularLinkedList rr=new RoundRobinCircularLinkedList();
        rr.addProcess(1,5,2);rr.addProcess(2,4,1);rr.addProcess(3,2,3);
        rr.simulate(2);
    }
}

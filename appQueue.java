package pQueue;
import java.util.Scanner;
class Order{
    String name;
    String item;
    int price;
    int qty;
    Order(String n,String i, int p, int q){
        name=n; item=i; price=p; qty=q;
    }
    String getName(){ return name; }
    String getItem(){ return item; }
    int getPrice(){ return price; }
    int getQty(){ return qty; }
}
class Node{
    Order order;
    Node next;   //link
    Node(){}
}
class Queue{
    Node front,rear;
    int count, total;
    Queue(){}
      void enqueue(Node OrderNode){
        if(rear==null){
            front=rear=OrderNode;
        }else{
            rear.next=OrderNode;
            rear=OrderNode;
        }
        total=total+(OrderNode.order.price*OrderNode.order.qty);
    }  
    void dequeue(){
    if(front==null){
        System.out.println("Queue is empty!");
        return;
    }

    String buyer = front.order.name;

    while(front != null && front.order.name.equals(buyer)){
        front = front.next;
    }

    if(front == null){
        rear = null;
    }

    System.out.println(buyer + " Out..");
}
    void view(){
    System.out.println("Order Queue");

    String buyer = "";

    for(Node t=front; t!=null; t=t.next){

        if(!t.order.name.equals(buyer)){
            if(!buyer.equals("")){
                System.out.println("]");
            }

            System.out.print("[" + t.order.name);
            buyer = t.order.name;
        }

        System.out.print("," + t.order.item
                + "," + t.order.price
                + "," + t.order.qty);
    }

    if(front != null){
        System.out.println("]");
      }
     }
    }
public class appQueue {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Queue queue = new Queue();
        int choice=0;
        do{
            System.out.println();
            System.out.println("App Order Queue");
            System.out.println("1. Order\n2. Process\n3. View");
            System.out.println("4. Exit");
            System.out.print("Choice = ");
            choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.print("Buyer's Name = ");
                    String buyer=sc.next();
                    int again;
                    do {
                    System.out.println("List of Goods : ");
                    System.out.println("1. Shoes\n2. Sandals");
                    System.out.println("3. jackets");
                    System.out.print("Choice = ");
                    int choice2 = sc.nextInt();
                    String item="";
                    if (choice2==1) item="Shoes";
                    else if (choice2==2) item="Sandals";
                    else if (choice2==3) item="Jacket";
                    System.out.print("Price = ");
                    int prc = sc.nextInt();
                    System.out.print("Quantity = ");
                    int qty = sc.nextInt();
                    
                    Order ord = new Order(buyer,item,prc,qty);
                    Node node = new Node();
                    node.order=ord;
                    queue.enqueue(node);
                    
                    System.out.print("Buy Again? (1.Yes / 2.No) : ");
                    again = sc.nextInt();
                    }while (again==1);
                    // input : buy Again 1.yes 2.no
                    // end loop
                    break;
                case 2:
                    queue.dequeue();
                    break;
                case 3:
                    queue.view();
                    break;
                case 4: System.out.println("Thank You...");
            }
            // switch case
        }while(choice!=4);
    }
}
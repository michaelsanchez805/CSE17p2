import java.util.Stack;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Test{
    public static void main(String[] args){
        //create a stack to hold integers
        Stack<Integer> postfixStack = new Stack<>();
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter a postfix expression: ");
        String postfix = keyboard.nextLine();
        String[] tokens = postfix.split(" ");
        try{
            for(String token : tokens){
                if(token.matches("\\d{1,}")){
                    int operand = Integer.parseInt(token);
                    postfixStack.push(operand);
                }
                else{
                    int operand1 = postfixStack.pop();
                    int operand2 = postfixStack.pop();
                    switch(token){
                        
                        case "+":
                            postfixStack.push(operand2 + operand1);
                            break;
                        case "-":
                            postfixStack.push(operand2 - operand1);
                            break;
                        case "*":
                            postfixStack.push(operand2 * operand1);
                            break;
                        case "/":
                            postfixStack.push(operand2 / operand1);
                            break;
                        default:
                            System.out.println("Invalid operator in postfix expression");
                    }
                }
            }
            //pop the result
            int result = postfixStack.pop();
            if(postfixStack.isEmpty()){
                System.out.println("Result: " + result);
            }
            else{
                System.out.println("Malformed postfix expression");
            }
        }
        catch(NoSuchElementException e){
            System.out.println("Malformed postfix expression");
        }
        
        //part 2: using priority queue
        PriorityQueue<PrintRequest> pQueue = new PriorityQueue<>();
        File file = new File("requests.txt");
        try{
            Scanner read = new Scanner(file);
            while(read.hasNext()){
                int id = read.nextInt();
                String group = read.next();
                long size = read.nextLong();
                PrintRequest pr = new PrintRequest(id, group, size);
                pQueue.offer(pr);
            }
            keyboard.close();
        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
        }
        //processing the requests
        long printSpeed = 1000000; //1MB per second
        long totalTime = 0;
        while(!pQueue.isEmpty()){
            PrintRequest pr = pQueue.poll();
            long time = pr.getSize()/printSpeed;//time to print
            totalTime += time;
            System.out.printf("%s\t%s\n" + pr + formatTime(time));
        }
        System.out.println("Total time printing: " + formatTime(totalTime));   

    }

    public static String formatTime(long time){
        return "00:00:00";
    }
}

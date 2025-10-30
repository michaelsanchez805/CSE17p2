import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileNotFoundException;


public class Test{
    public static <E1, E2> int search(ArrayList<Pair<E1, E2>> list, E1 key){
        for(int i = 0; i<list.size(); i++){
            Pair<E1, E2> pair = list.get(i); //get the pair at index i
            E1 pairFirst = pair.getFirst(); //get the first element of the pair
            if(pairFirst.equals(key)){ //compare it to the key
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args){//java Test
        //validate the arguments
        if(args.length==0){
            System.out.println("No arguments provided (states or trees)");
            System.exit(0);
        }
        if(args.length > 1){
            System.out.println("Too many arguments(one argument trees or states)");
            System.exit(0);
        }
        String type = args[0];
        if(!type.equals("trees") && !type.equals("states")){
            System.out.println("Invalid data type. states and trees are the only types available");
            System.exit(0);
        }

        switch(type){
            case "states":
                statesOperations();
                break;
            case "trees":
                treesOperations();
                break;
        }

    }
    public static void statesOperations(){
        ArrayList<Pair<String, String>> states = new ArrayList<>(50); //create a list with capacity = 10
        readStates(states, "states.txt");
        Scanner keyboard = new Scanner(System.in);
        int operation = 0;
        do{
            printMenu("states");
            operation = Integer.parseInt(keyboard.nextLine());
            switch(operation){
                case 1: //view
                    print(states);
                    break;
                case 2: //search
                    System.out.println("Enter a state: ");
                    String name = keyboard.nextLine();
                    int index = search(states, name);
                    if(index != -1){
                        System.out.println("State not found");
                    }
                    else{
                        System.out.println("State found: " + states.get(index));
                    }
                    break;
                case 3: //sort by name
                    states.sort(new ComparatorByFirst<String, String>());
                    print(states);
                    break;
                case 4: // sort by capital
                    states.sort(new ComparatorBySecond<String, String>());
                    print(states);
                    break;
                case 5: //exit
                    break;
                default:
                    System.out.println("Invalid operation (1-5)");
            }
        }while(operation != 5);
        keyboard.close();
    }

    public static <E> void print(ArrayList<E> list){
        for(E item : list){
            System.out.println(item);
        }
    } 

    public static void printMenu(String type){
        System.out.println("Select an operation:");
        System.out.println("1: view all " + type);
        System.out.println("2: search " + type + " by name");
        System.out.println("3: sort " + type + " states by name");
        if(type.equals("states"))
            System.out.println("4: sort " + type + " by capital");
        else
            System.out.println("4: sort " + type + " by height");
        System.out.println("5: exit");
    }

    public static void readStates(ArrayList<Pair<String, String>> list, String filename){
        File file = new File(filename);
        try{
            Scanner scanner = new Scanner(file);
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                String[] parts = line.split("\\|");
                if(parts.length==2){
                    String name = parts[0].trim();
                    String capital = parts[1].trim();
                    Pair<String, String> state = new Pair<>(name, capital);
                    list.add(state);
                }
            }
            scanner.close();
        }
        catch(FileNotFoundException e){
            System.out.println("File not found: ");
        
        }
    }

    public static void readTrees(ArrayList<Pair<String, Integer>> list, String filename){
        File file = new File(filename);
        try{
            Scanner scanner = new Scanner(file);
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                String[] parts = line.split("\\|");
                if(parts.length==2){
                    String name = parts[0].trim();
                    Integer height = Integer.parseInt(parts[1]);
                    Pair<String, Integer> tree = new Pair<>(name, height);
                    list.add(tree);
                }
            }
            scanner.close();
        }
        catch(FileNotFoundException e){
            System.out.println("File not found: ");
        
        }
    }


    public static void treesOperations(){
        ArrayList<Pair<String, Integer>> trees = new ArrayList<>(50); //create a list with capacity = 10
        readTrees(trees, "trees.txt");
        Scanner keyboard = new Scanner(System.in);
        int operation = 0;
        do{
            printMenu("trees");
            operation = Integer.parseInt(keyboard.nextLine());
            switch(operation){
                case 1: //view
                    print(trees);
                    break;
                case 2: //search
                    System.out.println("Enter a tree: ");
                    String name = keyboard.nextLine();
                    int index = search(trees, name);
                    if(index != -1){
                        System.out.println("Tree not found");
                    }
                    else{
                        System.out.println("Tree found: " + trees.get(index));
                    }
                    break;
                case 3: //sort by name
                    trees.sort(new ComparatorByFirst());
                    print(trees);
                    break;
                case 4: // sort by capital
                    trees.sort(new ComparatorBySecond());
                    print(trees);
                    break;
                case 5: //exit
                    break;
                default:
                    System.out.println("Invalid operation (1-5)");
            }
        }while(operation != 5);
        keyboard.close();
    }
}
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Comparator;
import java.util.Iterator;
public class Test{
    public static void main(String[] args) {
        ArrayList<Integer> animalAL = new ArrayList<>();
        try{
            Scanner read = new Scanner(new File("animals.txt"));
            while(read.hasNextLine()){
                String animal = read.nextLine();
                animalAL.add(Integer.parseInt(animal));
            }
            read.close();
        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
        }

        for(int i = 0; i<20; i++){
            int index = (int) Math.random() * animalAL.size(); // 0 to size-1
            String animal = animalAL.get(index).toString();
            //test add/contains/remove
            animalAL.add(index, Integer.parseInt(animal));
            animalAL.contains(animal);
            animalAL.remove(animal);


            System.out.printf("%-30s\t%-10d/t%-10d\t%-10d\n", animal, ArrayList.aIterations, ArrayList.cIterations, ArrayList.rIterations);
        }

        //local class -> custom comparator class
        class ComparatorByLength implements Comparator<String>{
            public int compare(String s1, String s2){
                return s1.length() - s2.length();
            }
        }

        animalAL.sort(null); //sort the element -> natural ordering
        System.out.println("ArrayList sorted in natural order:");
        //print the AL
        print(animalAL.iterator());
        System.out.println();

        animalAL.sort(new ComparatorByLength()); //sort the element by length
        System.out.println("ArrayList sorted by length:");
        print(animalAL.iterator());
        //print the AL
    }

    public static <E> void print(Iterator<E> iter){
        if(iter==null) return;
        while(iter.hasNext()){
            System.out.println(iter.next());
        }
    }
}
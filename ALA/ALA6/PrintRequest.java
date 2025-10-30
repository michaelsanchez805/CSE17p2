public class PrintRequest implements Comparable<PrintRequest>{
    private int id;
    private String group;
    private long size;
    //default constructor
    public PrintRequest(){
        id = 0;
        group = "batch";
        size = 0;
    }

    //overloaded constructor
    public PrintRequest(int id, String group, long size){
        this.id = id;
        this.group = group;
        this.size = size;
    }
    //getters
    public int getId(){
        return id;
    }
    public String getGroup(){
        return group;
    }
    public long getSize(){
        return size;
    }
    public void setId(int id){
        this.id = id;
    }
    public void setGroup(String group){
        this.group = group;
    }
    public void setSize(long size){
        this.size = size;
    }
    
    public String toString(){
        long temp = size;
        String out = "";
        if(size>1000000000){
            temp = temp/1000000000;
            out = temp + "GB";
        }
        else if(size>1000000){
            temp = temp/1000000;
            out = temp + "MB";
        }
        else if(size>1000){
            temp = temp/1000;
            out = temp + "KB";
        }
        else{
            out = temp + "Bytes";
        }
        return String.format("%-10d\t%-10s\t%-10d", id, group, size, out);
    }

    private int getPriority(){
        String[] priorities = {"root", "admin", "user", "batch"};
        for(int i = 0; i < priorities.length; i++){
            if(this.group.equals(priorities[i])){
                return i;
            }
        }
        return -1;//invalid group
    }

    public int compareTo(PrintRequest pr){
        return this.getPriority() - pr.getPriority();

    }
}
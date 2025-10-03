public class StudentClass{
    private int time;
    private String name;
    private int course;
    private int work;
    
    public StudentClass(int t,String n,int c,int w){
        time = t;
        name = n;
        course = c;
        work = w;
    }
    public int getTime(){
        return time;
    }
    public int getName(){
        return name;
    }
    public int getCourse(){
        return course;
    }
    public int getWork(){
        return work;
    }
}
 //Identifier-An identifier is the name used to identify classes, methods, variables, objects, labels, and packages.
//It is user-defined and helps the compiler recognize and refer to elements in a code.


class Student
{
    int id;
    String name;
    public void SetId(int sid){
        id=sid;
    }
    public int GetId(){
        return id;
    }
    public void SetName(String sname){
        name=sname;
    }
    public String GetName(){
        return name;
    }
    public static void main(String[] args){
       Student s=new Student();
       s.SetId(101);
       s.SetName("Trilok");
       System.out.println("ID "+s.GetId() +", NAME: "+s.GetName());
    }

}
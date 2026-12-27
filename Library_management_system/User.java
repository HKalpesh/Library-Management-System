class User{
    private final String name;
    private final String department;
    private final int rollNo;

    User(String name, String department , int rollno){
        this.name=name;
        this.department=department;
        this.rollNo=rollno;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getRollNo() {
        return rollNo;
    }
    public void displayInfo(){
        System.out.println("name: "+name+"\ndepartment: "+department+"\nRollNo: "+rollNo);
    }
}
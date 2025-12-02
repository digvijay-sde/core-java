package BasicsPartOne;



public  class Team {
    Member member; //this line declares a variable named member that can hold a reference to a Member Object

    //below given constructor allows you to create a Team object and immediately assign a Member object to its member attribute
    public Team(Member member){
        this.member=member;
    }


//this below is our main method
public static void main(String[] args) {

     //below line uses the Member blueprint and its constructor to create a concrete object named myMember.
    //this object now holds the data: name="digvijay",type="sena","level=10","rank=1".
    Member myMember = new Member("digvijay", "sena", 10, 1);

    //below line creates a concrete object named myTeam.
    //it passes the myMember object into the Teams constructor, so myTeam now holds a reference to the same"digvijay" member object.
    Team myTeam = new Team(myMember);

    //below lines print the date but the steps behind in sequence are:
    // a- it starts with myTeam object.
    //b-it accesss the member attibutes inside myTeam("which is the "digvijay" object.)
    //c-it calls the getName() method on that member object.
    //d-the getName() method returns the String "digvijay", which is printed to the console .
    System.out.println(myTeam.member.getName());
    System.out.println(myTeam.member.getType());
    System.out.println(myTeam.member.getLevel());
    System.out.println(myTeam.member.getRank());
}
}
//CLASS MEember acts as a blurprint for creating member objects
class Member{
    //below are 4 attributes that defines characteristics(data) that every member will have.
    private  String name; //private variable means these variables can only be dirctly changed from inside the Member clas itself,promoting data security
    private String type;
    private  int level;
    private int rank;


    //below is the constructor- special method that runs only when you create a new Member object.
    //It takes values like digvijay(for name) and uses them to set the initial values for the new objects attributes.
    public Member(String name,String type,int level,int rank){
        this.name=name;
        this.type=type;
        this.level=level;
        this.rank=rank;
    }

    //we use private here because it prvents outside entities from accessing
    //our variables

    //below are getter methods - these allow you to safely read the private data from outside the class.
    //since the variables are private, you ve to use thse public "get" methods to access the information.
    public String getName(){
        return this.name;
    }
    public String getType(){
        return this.type;

    }
    public int getLevel(){
        return this.level;
    }
    public int getRank(){
        return this.rank;
    }
}

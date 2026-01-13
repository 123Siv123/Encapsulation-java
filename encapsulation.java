/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
class mobilenumber{
    private long phno;
    private String name;
    private float rechargeamnt;
    
    public long getPhno(){
        return phno;
    }
    public void setPhno(long phno){
        this.phno=phno;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public float getRechargeamnt(){
        return rechargeamnt;
    }
    public void setRechargeamnt(float rechargeamnt){
        this.rechargeamnt=rechargeamnt;
    }
}
public class Main{
    public static void main (String[] args) {
    mobilenumber m=new mobilenumber();
    m.setPhno(101010111);
    m.setName("siv");
    m.setRechargeamnt(389.01f);
    System.out.println(m.getPhno());
    System.out.println(m.getName());
    System.out.println(m.getRechargeamnt());
    }
}






















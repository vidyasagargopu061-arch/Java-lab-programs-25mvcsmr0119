
package week4;

class Mallareddy {
    private int id;
    private String pwd;

    // Parameterized constructor
    public Mallareddy(int id, String pwd) {
        this.id = id;
        this.pwd =pwd;
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getPwd() {
        return pwd;
    }

    // Setters
    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public void setId(int id) {
        this.id = id;
    }
}

public class MallareddyEX {
    public static void main(String[] args) {

        Mallareddy obj = new Mallareddy(125, "chinnu");

        System.out.println("ID: " + obj.getId());
        System.out.println("Password: " + obj.getPwd());

        // Updating values
        obj.setId(126);
        obj.setPwd("chitti");

        System.out.println("Updated ID: " + obj.getId());
        System.out.println("Updated Password: " + obj.getPwd());
    }
}


package week4;
class sagarDad{
    int height(){
        return 119;
    }

}

class sagar extends sagarDad{
    int height(){
        return 540;
    }


}

public class inheritanceEx {
    public static void main(String[] args) {
        sagar obj = new sagar();
        System.out.println(obj.height());

    }
}
 /*
 inheritance
 acquiring properties & methods from 1 class to another class

 total 5

 single
 multi level
 hierarchial


 java doesnt support multiple & hybrid
  */
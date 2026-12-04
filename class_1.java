public class class_1 {
    static int drid=12;
    static String drname="rajuu";

    int compid=11;
    String compname="ramu";


    public static void main(String[] args) {
        System.out.println("hello madhav!!");
        System.out.println("welcome to vcube");
        System.out.println(drid);
        System.out.println(drname);

        class_1 obj=new class_1();
        System.out.println(obj.compid);
        System.out.println(obj.compname);

        drid=14;
        drname="rajitha";
        System.out.println("drid : " + drid);
        System.out.println("drname : " + drname);
        System.out.println("compid : " + obj.compid);
        System.out.println("compname : " + obj.compname);


//        class_1 obj1=new class_1();
//
//        drid=14;
//        drname="rajitha";
//
//        obj1.compid=11;
//        obj1.compname="ramu";

        // instace is alwasy dependent on objectb referance where statcic can modify or accec without depending on instance
        // if we want to accec instance data in static area we need to create obj

    }
}

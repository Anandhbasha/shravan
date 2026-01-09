public class Loops {
    public static void main(String[] args) {
//        while

//        while(condition){
//
//        }
//        int a = 10;
//
//        while(a>5){
//            System.out.println("While is working");
//            a--;
//        }
//    NON PREMITVE
//        String
//        int [] num = {10,20,30,40,50};
//        String name = "Karthick";
//        0,1,2,3,4
//        System.out.println(num[0]);
//        System.out.println(num[1]);
//        System.out.println(num[2]);
//        System.out.println(num[3]);
//        System.out.println(num[4]);
//        int a =0;
//        while(a<name.length){
//            System.out.println(num[a]);
//            ++a;
//        }
//        do while
//        do{
//
//        }while (condition)
//        do{
//            System.out.println("Do while is working");
//        }while (10<5);
//        for
//        for(int i =0;i<num.length;i++){
//            System.out.println(num[i]);
//        }

        int [] a ={10,20,30};

//        for (int i=a.length-1;i>=0;i--){
//            System.out.println(a[i]);
//        }
        int sum = 0;
        for(int i=0;i<a.length;i++){
            sum+=a[i];
        }
        System.out.println(sum);
    }
}

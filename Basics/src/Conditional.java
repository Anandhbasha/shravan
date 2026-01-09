public class Conditional {
    public static void main(String[] args) {
//        int age = 17;
//        if(age>=18){
//            System.out.println("He is eligible to vote");
//        }else {
//            System.out.println("He is not eligible to vote");
//        }

//        int marks = 75;
//
//        if (marks>=90){
//            System.out.println("Grade A");
//        }
//        else if (marks>=70){
//            System.out.println("Grade B");
//        }
//        else if (marks>=50){
//            System.out.println("Grade C");
//        }
//        else{
//            System.out.println("Fail");
//        }

//        switch

        String today = "Wednesday";

        switch (today){
            case "Monday":System.out.println("Today is Monday");break;
            case "Tuesday":System.out.println("Today is Tuesday");break;
            case "Wednesday":System.out.println("Today is Wednesday");break;
            case "Thursday":System.out.println("Today is Thursday");break;
            case "Friday":System.out.println("Today is Friday");break;
            case "Saturday":System.out.println("Today is Saturday");break;
            default:System.out.println("Today is Sunday");break;
        }


    }
}

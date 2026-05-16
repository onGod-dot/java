public class DivisibleNumbers {
    public static void main(String[] args){
        System.out.println("Numbers divisible by 3 or 4 from 30 to 60 not both : ");

        for(int i = 30; i <= 60; i++){
            if((i % 3 == 0 || i % 4 == 0)&& !(i % 3 == 0 && i % 4 == 0)){
                System.out.print(i + " ");
            }
        }



    }
}

public class iteration{
    public static void main(String[] args){
        for(int i = 0; i < 7 ; i+= 1){
            System.out.println(i);

            EvenNumber(args);
            loop(args);
        }
    }
    private static void EvenNumber(String[] args){
        int i = 2;
        while(i <= 20){
            System.out.println(i);
            i +=2;
        }

    }

    private static void loop(String[] args){
        int i = 2;

        while(true){
            System.out.println(i);
            i+= 2;
            if(i > 11){
                break;
            }
            
        }
    }
}
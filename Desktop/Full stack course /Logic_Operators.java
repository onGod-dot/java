public class Logic_Operators {
  public static void main(String[] args) {
      int i = 4;
      int j = 2;

      if (i != j) {
          System.out.println("i is not equal to j");
         
      }
      else{
        System.out.println("i is equal to j");
      }

     execLogic(args);  
     execOr(args);
     execBooleen(args);
     execPrecedence(args);
  }

  private static void execLogic(String[] args) { 
      int i = 3, j = 3, k = 7, l = 5;

      if (i == j && k > l) {
          System.out.println("i equals j and k is greater than l");
      }
      else {
        System.out.println("Or it is not true ");
    }
    
  }
  private static void execOr(String[] args){
    int  i = 2 , u = 4, w = 2, s = 6;
    if (i == w || u != s){
      System.out.println("it is true ");
    }else{
      System.out.println("it is not true ");
    }
  }
  private static void execBooleen(String[] args ){
    int a = 1;
    int b = 2;

  boolean result = !(a > b);
  System.out.println(result);
  }
  private static void execPrecedence(String[] args){
    int a = 1, b = 2, c = 3, d = 1;

if (a == d || b == c && c == 5) {
    System.out.println("This code will execute");
}else{
  System.out.println("This code will not execute");
}
  }
}

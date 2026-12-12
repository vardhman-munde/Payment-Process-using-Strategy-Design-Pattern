public class NetBanking{
  static void countdown(int n) {
    if (n < 513) {
    	char i= (char)n;
      System.out.print(n+")  "+i+ "\n");
      countdown(n + 1);
    }
  }

  public static void main(String[] args) {
    countdown(0);
  }
}
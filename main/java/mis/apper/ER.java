
package mis.apper;

/**
 *
 * @author user
 */
public class ER {

    private double amout;
    private double rate;

    public ER()
    {
         System.out.println("新物件產生!沒有給金額匯率!");
    }
    //建構子Constructor 初始化  初值需要在此被設定!!!
    public ER(  int a, int r   )
    {
        amout = a;
        rate = r;
        System.out.println("新物件產生!有金額匯率!");
    }
    
    public void info() {
        System.out.println("金額:" + amout);
        System.out.println("匯率:" + rate);
        System.out.println("ans: " + toTWD());

    }

//    =

    public double toTWD() {
        return amout*rate;
    }

    public void setAmout(double a) {
        amout = a;
    }

    public void setRate(double r) {
        rate = r;
    }

    public void showAmout() {
        System.out.println("amout: " + amout);
    }

    // public static void main(String[] args) {
    // }
    
}

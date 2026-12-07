public class GitApp {

    public static void main(String[] args) {

        int a = 5;
        int b = 10;
        int sum = 0;

        sum = sum(a,b);
        System.out.println(sum);
    }

    public static int sum(int a,int b){
        return a+b;
    }

    public static int sub(int a, int b){
        return a-b;
    }
}

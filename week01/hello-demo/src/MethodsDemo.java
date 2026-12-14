public class MethodsDemo {

    // ===== 1. 无参无返回值 =====
    static void printLine() {
        System.out.println("--------------------");
    }

    // ===== 2. 有参无返回值 =====
    static void printTitle(String text) {
        System.out.println("== " + text + " ==");
    }

    // ===== 3. 有参有返回值 =====
    static int add(int a, int b) {
        return a + b;
    }

    // ===== 4. 方法重载：同名不同参数 =====
    static int add(int a, int b, int c) {
        return a + b + c;
    }

    static double add(double a, double b) {
        return a + b;
    }

    // ===== 5. 值传递：基本类型传的是「副本」 =====
    //static void trySwap(int x, int y) {
       // int t = x;
      //  x = y;
      //  y = t;
    // }   <-- 这一行的 } 忘了注释，会把 class 提前关闭

    // ===== 6. 值传递：数组传的是「地址副本」，改内容有效 =====
    static void fillArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] * 2;
        }
    }

    // ===== 7. 递归 =====
    static int factorial(int n) {
        if (n <= 1) {          // 出口，必须有
            return 1;
        }
        return n * factorial(n - 1);
    }

    // ===== 8. 可变参数 =====
    static int sum(int... nums) {
        int total = 0;
        for (int v : nums) {
            total += v;
        }
        return total;
    }
    //===== 9.求最大值 =====
    static int max(int a ,int b){
        if(a>b){
            return a;
        }else{
            return b;
        }
    }
    //===== 10.判断素数 =====
    static boolean isPrime(int n){
        if(n<2)return false;
        for(int i=2;i*i<=n;i++){
            if (n%i==0){
                return false;
            }
        }
        return true ;
    }
    //===== 11.交换 =====
    static void trySwap(int[] arr) {
        int temp = arr[0];
        arr[0] = arr[1];
        arr[1] = temp;
    }

    public static void main(String[] args) {
        printLine();
        printTitle("调用不同形式的方法");
        System.out.println("add(3, 5)      = " + add(3, 5));
        System.out.println("add(1, 2, 3)   = " + add(1, 2, 3));
        System.out.println("add(1.5, 2.5)  = " + add(1.5, 2.5));

        printLine();
        printTitle("值传递：基本类型");
        System.out.println("a=10,b=20");
        int[] arr={10,20};
        trySwap(arr);
        System.out.println("调用 trySwap 之后：a = " + arr[0] + ", b = " + arr[1] + "  （成功！）");

        printLine();
        printTitle("值传递：数组");
        int[] data = {1, 2, 3};
        fillArray(data);
        System.out.print("调用 fillArray 之后：");
        for (int v : data) {
            System.out.print(v + " ");
        }
        System.out.println(" （每个都翻倍了）");

        printLine();
        printTitle("递归");
        System.out.println("5! = " + factorial(5));

        printLine();
        printTitle("可变参数");
        System.out.println("sum(1,2,3)     = " + sum(1, 2, 3));
        System.out.println("sum(1..10)     = " + sum(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

        printLine();
        printTitle("求最大值");
        System.out.println("17和42中较大的是"+max(17,42));

        printLine();
        printTitle("素数");
        System.out.println("97是否为素数 "+isPrime(97));
        System.out.println("100是否为素数 "+isPrime(100));
        System.out.println("2-30中的素数为：");
        for(int i=2;i<31;i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        printLine();
    }
}

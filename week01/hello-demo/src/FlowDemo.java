/**
 * 第 3 课：分支与循环
 * 每个知识点一个方法，main 里依次调用。
 */
public class FlowDemo {
    public static void main(String[] args) {
        checkLeapYear(2024);
        checkLeapYear(2026);
        grade(82);
        sumTo100();
        multiplicationTable();
    }

    // ===== 1. if / else if / else =====
    static void checkLeapYear(int year) {
        if (year % 400 == 0) {
            System.out.println(year + " 是闰年（能被 400 整除）");
        } else if (year % 4 == 0 && year % 100 != 0) {
            System.out.println(year + " 是闰年");
        } else {
            System.out.println(year + " 不是闰年");
        }
    }

    // ===== 2. switch =====
    static void grade(int score) {
        switch (score / 10) {
            case 10:
            case 9:
                System.out.println(score + " 分 → A");
                break;
            case 8:
                System.out.println(score + " 分 → B");

            case 7:
                System.out.println(score + " 分 → C");
                break;
            case 6:
                System.out.println(score + " 分 → D");
                break;
            default:
                System.out.println(score + " 分 → 不及格");
        }
    }

    // ===== 3. for 循环 =====
    static void sumTo100() {
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("1 到 100 的和 = " + sum);
    }

    // ===== 4. 嵌套 for：九九乘法表 =====
    static void multiplicationTable() {
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + "*" + i + "=" + (i * j) + "\t");
            }
            System.out.println();
        }
    }
}

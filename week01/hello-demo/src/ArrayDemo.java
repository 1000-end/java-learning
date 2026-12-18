import java.util.Arrays;

public class ArrayDemo {

    public static void main(String[] args) {
        // ===== 1. 三种创建方式 =====
        int[] a = new int[5];                 // 只给长度，元素全是 0
        int[] b = {3, 1, 4, 1, 5};            // 直接给值（最常用）
        int[] c = new int[]{2, 7, 1, 8};      // 完整写法

        System.out.println("a 默认值：" + Arrays.toString(a));
        System.out.println("b = " + Arrays.toString(b));

        // ===== 2. 下标与 length =====
        System.out.println("b[0] = " + b[0]);
        System.out.println("b 的长度 = " + b.length);
        System.out.println("最后一个元素 = " + b[b.length - 1]);

        // ===== 3. 遍历：普通 for 和 for-each =====
        System.out.print("for 遍历：");
        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + " ");
        }
        System.out.println();

        System.out.print("for-each：");
        for (int v : b) {
            System.out.print(v + " ");
        }
        System.out.println();

        // ===== 4. 求和、求最大值 =====
        System.out.println("b 的和 = " + sum(b));
        System.out.println("b 的最大值 = " + max(b));

        // ===== 5. 数组作为返回值 =====
        int[] doubled = doubled(b);
        System.out.println("每个元素 ×2：" + Arrays.toString(doubled));
        System.out.println("原数组没变：" + Arrays.toString(b));

        // ===== 6. 排序（Arrays 工具类）=====
        int[] d = {5, 2, 9, 1, 7};
        Arrays.sort(d);
        System.out.println("排序后：" + Arrays.toString(d));

        // ===== 7. 二维数组 =====
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6}
        };
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // ===== 8. 越界异常 =====
        try {
            System.out.println(d[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("越界了：" + e.getMessage());
        }
        System.out.println("20,30,60,70的平均值为"+average(new int[]{20,30,60,70}));

        int[] nums={2,3,4,1,6,9,0,5};
        reverse(nums);
        System.out.println("交换后为"+Arrays.toString(nums));

        int[]dim={2,3,1,4,1,3,1,2,3,1,2,1,3,1,1,3,41,7,1,8,9,5,9,1,4};
        int res= count(dim,1);
        System.out.println("'1'的个数为"+res);

        int[] hum={2,1,3,1,43,5,2,3,67,23};
        bubbleSort(hum);
        System.out.println("升序排序后为"+Arrays.toString(hum));
    }
    static int sum(int[] arr) {
        int total = 0;
        for (int v : arr) {
            total += v;
        }
        return total;
    }

    static int max(int[] arr) {
        int m = arr[0];              // 从第一个开始比，不能写 0
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > m) {
                m = arr[i];
            }
        }
        return m;
    }

    static int[] doubled(int[] arr) {
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = arr[i] * 2;
        }
        return result;}
        //===== 9.计算平均值=====
        static double average(int[] arr){
            int sum=0;
                    for(int i=0;i<arr.length;i++){
                        sum+=arr[i];
                    }
                    return (double)sum/arr.length;
        }



        //===== 10.反转数组 =====
        static void reverse(int[] arr){
            for (int i=0;i<arr.length/2;i++){
               int temp=arr[i];
               arr[i]=arr[arr.length-1-i];
               arr[arr.length-1-i]=temp;
            }
        }


        //===== 11.统计出现次数 =====
        static int count(int[] arr, int target){
            int cnt = 0;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == target) {
                    cnt++;
                }
            }
            return cnt;
        }


       //===== 12.冒泡排序 =====
        static void bubbleSort(int[] arr){
            for(int i=0;i<arr.length-1;i++){
                for(int j=0;j<arr.length-1-i;j++){
                    if(arr[j]>arr[j+1]){
                        int temp=arr[j];
                        arr[j]=arr[j+1];
                        arr[j+1]=temp;
                    }
                }
            }
        }

    
}

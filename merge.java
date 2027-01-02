import java.util.Scanner;

class MergeArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a[] = new int[3];
        int b[] = new int[3];
        int c[] = new int[6];

        System.out.println("Enter first sorted array:");
        for(int i = 0; i < 3; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter second sorted array:");
        for(int i = 0; i < 3; i++) {
            b[i] = sc.nextInt();
        }

        int i = 0, j = 0, k = 0;

        while(i < 3 && j < 3) {
            if(a[i] < b[j]) {
                c[k] = a[i];
                i++;
            }
            else {
                c[k] = b[j];
                j++;
            }
            k++;
        }

        while(i < 3) {
            c[k++] = a[i++];
        }

        while(j < 3) {
            c[k++] = b[j++];
        }

        System.out.println("Merged array:");

        for(int x = 0; x < 6; x++) {
            System.out.print(c[x] + " ");
        }
    }
}

public class Q18 {
    public static void main(String[] args) {
        int n=5;

        //upper triangle
        for(int i=0; i<n-2; i++) {
            for(int j=0; j<Math.pow(2, i); j++) {
                System.out.print(" *");
            }
            System.out.println();
        }
        //lower triangle
        for(int i=0; i<n; i++) {
            for(int j=n; j>i; j--) {
                System.out.print(" *");
            }
            System.out.println();
        }
    }
}

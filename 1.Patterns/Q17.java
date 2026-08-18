public class Q17 {
    public static void main(String[] args) {
        int n=5;

        for(int i=0; i<n; i++) {
            //spaces
            for(int j=0; j<n-i-1; j++) {
                System.out.print("  ");
            }
            //ascending
            for(int k=1; k<=i+1; k++) {
                System.out.print(k + " ");
            }
            //descending
            for(int l=i; l>0; l--) {
                System.out.print(l + " ");
            }
            System.out.println();
        }
    }
}

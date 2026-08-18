public class Q19 {
    public static void main(String[] args) {
        int n=5;

        for(int i=0; i<n; i++) {
            //space
            for(int j=0; j<n-i-1; j++) {
                System.out.print("  ");
            }
            //descending
            for(int k=n; k>n-i-1; k--) {
                System.out.print(k + " ");
            }
            //ascending
            for(int l=n-i+1; l<=n; l++) {
                    System.out.print(l + " ");
            }
            System.out.println();
        }

        
    }
}

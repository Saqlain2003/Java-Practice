public class Q16 {
    public static void main(String[] args) {
        int n = 5;
        char ch = 'A';
        
        for (int i=0; i<n; i++) {
            //space
            for(int j=0; j<n-i-1; j++) {
                System.out.print("  ");
            }
            //Alphabets
            for(int k=1; k<=2*i+1; k++) {
                System.out.print(ch++ + " ");
            }
            System.out.println();
        }
    }
}

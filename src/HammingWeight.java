public class HammingWeight {

    static int hammingWeight(int n){
        int count = 0;
        while(n  > 0  ){
            if(( n & 1) == 1) {
                count++;
            }
            n = n >> 1;
        }
        return count;
    }
    static void main(String[] args) {
        int f = hammingWeight(11);
        System.out.println(f);
    }
}

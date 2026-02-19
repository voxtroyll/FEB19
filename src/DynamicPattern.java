public class DynamicPattern {
    static void main(String[] args) {
        for(int r = 1; r<=3 ;r++){
            for(int c=1; c<=13 ; c++){
                if ( ((r + c ) % 4 == 0 ) || ((r == 2) && ( c % 4 == 2) && (c % 2 == 0 ))){
                    System.out.print("* ");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}

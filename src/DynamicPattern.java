public class DynamicPattern {
    static void main(String[] args) {
        for(int r = 1; r<=3 ;r++){
            for(int c=1; c<=13 ; c++){
                if ( (c%4 == 3) || (c%2 == 0)|| (c% 1 == 1)) {
                    System.out.print(" * ");
                }else{
                    System.out.print(" ");
                }

            }
            System.out.println();

        }
    }
}

package test_programs;

public class NestedPattern {
    public static void main(String[] args){
        int n = 7;

        for( int i = 0; i<n; i++){
            for(int j =0; j<n; j++){
             //   if(i == j || j== i+1 || j == i+2 || i == n/5 || j == i-1  || i+j<=n-1){

                 //   if(i == j-1 || j== i+1 || j == i+2 || j == i-1  ){

                if((j>=3-i&&j<=3-i) || (j>=5-i && j<=5+i)){
                    System.out.print(" * ");
                }
                else
                    System.out.print(" ");
            }
            System.out.println();
        }


        for( int i = 4; i<=1; i++){
            for(int j =0; j<n; j++){
                //   if(i == j || j== i+1 || j == i+2 || i == n/5 || j == i-1  || i+j<=n-1){

                //   if(i == j-1 || j== i+1 || j == i+2 || j == i-1  ){

                if((j>=3-i&&j<=3-i) || (j>=5-i && j<=5+i)){
                    System.out.print(" * ");
                }
                else
                    System.out.print(" ");
            }
            System.out.println();
        }

         }

}

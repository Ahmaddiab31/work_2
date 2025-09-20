import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random =new Random();
        int p=0;
        int n=10000;
        int l=10000;
        int y=10000;
        int q=10000;
        int[] sortarr =new int[1000];
        for(int i =0;i< sortarr.length;i++){
            sortarr[i]=random.nextInt(10000);
        }
        System.out.println(Arrays.toString(sortarr));

        for(int i=0;i<sortarr.length;i++){
            p=sortarr[i];
            if(p%21==0&&p!=0&&n>p) {
                n=p;
            }
            if(p%7==0&&p!=0&&l>p) {
                l=p;
                }
            if(p%3==0&&p!=0&&y>p) {
                y=p;
                }
            if(q>p) {
                q=p;
            }
        }
        q=q*n;
        l=l*y;
        if(q==0){
            System.out.println(-1);
        }
        if(q>l){
            System.out.println(l);
        }else {
            System.out.println(q);
        }

    }}






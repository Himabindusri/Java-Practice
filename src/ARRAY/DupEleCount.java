package ARRAY;

import java.util.Scanner;

    public class DupEleCount {

        public static void main(String[] args){

            Scanner sc=new Scanner(System.in);

            int n=sc.nextInt();

            int[] arr=new int[n];

            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }

            int duplicate=0;

            for(int i=0;i<n;i++){

                boolean printed=false;

                for(int j=0;j<i;j++){

                    if(arr[i]==arr[j]){
                        printed=true;
                        break;
                    }
                }

                if(printed){
                    duplicate++;
                }
            }

            System.out.println(duplicate);

        }
    }
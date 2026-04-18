import java.util.Scanner;
class BinarySearch{
    int binarySearch(int arr[], int x){
        int l=0;
        int r=arr.length-1;
        while (l<=r){
            int m=l + (r-l)/2;

            if(arr[m]==x){
                return m;
            }
            if (arr[m]<x){
                l=m+1;
            }
            else{
                l=m-1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n=sc.nextInt();

        int arr[]=new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the target element: ");
        int x=sc.nextInt();

        BinarySearch ob=new BinarySearch();
        int result=ob.binarySearch(arr, x);

        if (result== -1){
            System.out.println("Elements not found in the array ");
        }else{
            System.out.println("Element present at index: "+ result);
        }

    }
}
class RECURSION{
    public static void printRecursion(int n){
        if(n == 1){
            System.out.println(n);
            return;
        }
        printRecursion(n-1);
        System.out.println(n);
       

    }
    public static int fact(int n){
        if( n == 0){
            return 1;
        }
        int fnm1 = fact(n-1);
        int fn = n * fact(n-1);
        return fn;
    }
    public static int fib(int n){
        if( n == 0 || n == 1){
            return n;
        }
        int fib1 = fib(n-1);
        int fib2 = fib(n-2);
        return fib1 + fib2;
    }
    public static boolean isSorted(int arr[], int i ){
        if( i== arr.length -1){
            return true;
        }
        if(arr[i] > arr[i+1]){
            return false;
        }
        return isSorted(arr , i+1);
    }
    public static int lo(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        }
        int isFound = lo(arr,key, i+1);
        if( isFound == -1 &&arr[i] == key){
            return i;
        }
        return isFound;
    }
    public static int power(int x, int n){
        if( n == 0){
            return 1;
        }
        int half = power(x , n/2);
        int halfpowsq = half * half;
        if( n%2 != 0){
            return x *halfpowsq;
        }
        return halfpowsq;
    }
    public static int tiling(int n){
        if( n == 0 || n == 1){
            return 1;
        }
        return tiling(n-1) + tiling(n-2);
    }
    public static void removeDup(String str ,boolean map[],StringBuilder newstr,int idx ){
        if( idx == str.length()){
            System.out.println(newstr);
            return;
        }
        char currstr = str.charAt(idx);
        if(map[currstr - 'a'] == true){
            removeDup(str , map ,newstr, idx+1);
        }else{
            map[currstr - 'a'] = true;
            removeDup(str , map,newstr.append(currstr) , idx+1 );

        }
    }
    public static int friendspair(int n){
        if( n ==1 || n ==2){
            return n;
        }
        return friendspair(n-1) + (n-1)*friendspair(n-2);
    }
    public static void printBinString(int n , String str ,int lastplace){
        if(n==0){
            System.out.println(str);
            return;
        }
        printBinString(n-1, str+"0" , 0);
        if(lastplace == 0){
            printBinString(n-1 , str+"1", 1);
        }
    }
    //For a given integer array of size N. You have to find all the occurrences
    //(indices) of a given element (Key) and print them. Use a recursive function to solve this
    //problem.
    //Sample Input : arr[ ] = {3, 2, 4, 5, 6, 2, 7, 2, 2}, key = 2
    //Sample Output : 1 5 7 
    public static void find(int n ,int arr[], int key){
        if(n == arr.length){
            return;
        }
        if(arr[n] == key){
            System.out.println(n);
        }
        find(n+1 , arr, key);

    }
    public static void numbertoStr(int n , String arr[]){
        if( n == 0){
            return;
        }
        int unit = n%10;
        numbertoStr(n/10, arr); 
        
        System.out.print(arr[unit]+" ");
       
        

    }
    public static void print(int n){
        if( n == 0){
            return;
        }
         System.out.print(n+" ");
        print(n-1);
       
    }
    public static void findlengthOfString(int n ,String str){
        if( n == str.length()){
            System.out.println(n);
            return;
        }
        findlengthOfString(n+1,str);
    }

    public static void mergesort(int arr[], int si , int ei){
        if(si>=ei){
            return;
        }
        
        int mid = si +(ei-si)/2;
        mergesort(arr , si , mid);
        mergesort(arr, mid+1 , ei);

        merge(arr, si , mid , ei);

    }
    public static void merge(int arr[], int si , int mid , int ei){
        int temp[] = new int[ei-si+1];
        int i = si;
        int j = mid+1;
        int k=0;
         while(i<=mid && j<=ei){
            if(arr[i]< arr[j]){
                temp[k] = arr[i];
                i++;
            }else{
                temp[k] = arr[j];
                j++;
            }
            k++;
        
        }
        while(i<=mid){
            temp[k++] = arr[i++];
        }
        while(j<=ei){
            temp[k++] = arr[j++];
        }
        //copy to the original arr
        for(k=0,i=si;k<temp.length;k++,i++){
            arr[i] = temp[k];
        }
    }
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void quickSort(int arr[] , int si , int ei){
        if(si>=ei){
            return;
        }
        int pidx = partation(arr , si , ei);
        quickSort(arr, si , pidx-1);
        quickSort(arr, pidx+1 , ei);
    }
    public static int partation(int arr[] , int si , int ei){
        int pivot = arr[ei];
        int i = si-1;
        for(int j=si;j<ei;j++){
            if(arr[j] <= pivot){
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
            
        }
        i++;
        int temp =pivot;
        arr[ei] = arr[i];
        arr[i] = temp;
        return i;

    }

    public static void main(String[] args){
        int arr[] = { 6,3,9,5,2,8};
        quickSort(arr, 0 , arr.length-1);
        printArr(arr);
       
        
    }
}
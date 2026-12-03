class DEVIDEANDCONQUERE{
    public static int search(int arr[], int si,int target,  int ei){
        //basecase
        if(si>ei){
            return -1;
        }
        //work
        int mid= si + (ei-si)/2;
        if(arr[mid] == target){
            return mid;
        }
        //line 1
        if(arr[si]<= arr[mid]){
            if(arr[si] <= target && target <= arr[mid]){
                return search(arr,si,target , mid-1 );
            }else{
                return search(arr, mid+1 , target , ei);
            }
        }
        //L2
        else{
            if(arr[mid] <= target && target <= arr[ei]){
                return search(arr,mid+1 , target , ei);
            }else{
                return search(arr, 0, target , mid-1);
            }
        }

    }
    public static void main(String[] args){
        int arr[] = {4,5,6,7,0,1,2};
        int target =2;
        int idx = search(arr, 0 ,target, arr.length-1);
        System.out.println(idx);
      

    }
}
class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        int n= nums1.length;
        int m= nums2.length;
        int sum= 0;
        int i=0 , j=0 ,k=0;
        int arr[][] = new int[n+m][2];

        while(i<n&&j<m){
            if (nums1[i][0]== nums2[j][0]){
                sum = nums1[i][1]+nums2[j][1];
                arr[k][0]=nums1[i][0];
                arr[k][1]=sum;
                i++;
                j++;
                k++;
            }
            else if(nums1[i][0]<nums2[j][0]){
                arr[k][0]=nums1[i][0];
                arr[k][1]=nums1[i][1];
                i++;
                k++;
            }
            else{
                arr[k][0]=nums2[j][0];
                arr[k][1]=nums2[j][1];
                j++;
                k++;
            }
        }
        while(i<n){
            arr[k][0]=nums1[i][0];
            arr[k][1]=nums1[i][1];
            i++;
            k++;
        }
        while(j<m){
            arr[k][0]=nums2[j][0];
            arr[k][1]=nums2[j][1];
            j++;
            k++;
        }
        return Arrays.copyOf(arr, k);

    }
}
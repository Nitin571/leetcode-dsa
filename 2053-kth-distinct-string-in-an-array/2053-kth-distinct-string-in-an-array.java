class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        HashMap<String,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        int i = 0;
        String ans ="";
        while(k > 0 && i < n){
            if(map.get(arr[i]) == 1){
                ans = arr[i];
                k--;
            }
            i++;
        }
        if(k > 0){
            return "";
        }
        return ans;
    }
}
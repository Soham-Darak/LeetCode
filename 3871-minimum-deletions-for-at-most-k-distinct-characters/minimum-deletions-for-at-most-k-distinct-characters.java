class Solution {
    public int minDeletion(String s, int k) {
        if(k <= 0) return s.length();

        int[] freq = new int[26];
        int count = 0;
        for(char c : s.toCharArray()){
            if(freq[c - 'a']== 0){
                count++;
            }
            freq[c - 'a']++;
        }
        if(count <= k) return 0;
        Arrays.sort(freq);

        int delet = 0;
        int remove = count-k;

        for(int i = 0; i < 26 && remove > 0;i++){
            if(freq[i] > 0){
                delet += freq[i];
                remove--;
            }
        }
        return delet;
    }
}
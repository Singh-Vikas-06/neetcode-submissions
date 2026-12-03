class Solution {
    public int compress(char[] chars) {
        int idx = 0;
        for(int i=0;i<chars.length;i++){
            int count = 0 ;
            char ch = chars[i];
            while(i<chars.length && chars[i]==ch){
                count++;
                i++;
            }

            if(count==1){
                chars[idx++]=ch;
            }else{
                String str = Integer.toString(count);
                chars[idx++]=ch;
                for(char dig :str.toCharArray()){
                    chars[idx++]=dig;
                }
            }
            i--;
        }
        return idx;

    }
}
class MinimumRecolor {
    public int minimumRecolors(String blocks, int k) {
        int l=0;
        int c=0;
        int min=Integer.MAX_VALUE;
        for(int r=0;r<blocks.length();r++){
            if(blocks.charAt(r)=='W'){
                c++;
            }
            if(r-l+1==k){
                min=Math.min(c,min);
                if(blocks.charAt(l)=='W'){
                    c--;
                }
                l++;

            }
        }
        return min;
    }
    public static void main(String args[]){
        MinimumRecolor obj=new MinimumRecolor();
        String blocks="WBBWWBBWBW";
        int k=7;
        int result=obj.minimumRecolors(blocks,k);
        System.out.println(result);
    }
}
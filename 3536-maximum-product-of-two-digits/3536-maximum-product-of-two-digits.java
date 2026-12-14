class Solution {
    public int maxProduct(int n) {
        int fm = Integer.MIN_VALUE;
        int sm = Integer.MIN_VALUE;
        while(n > 0){
            int rem = n%10;
            System.out.println(rem);
            n /=10;
            if(rem > fm){
                sm = fm;
                fm = rem;

            }else if(rem > sm){
                sm = rem;
            }
        }
        return fm*sm;
    }
}
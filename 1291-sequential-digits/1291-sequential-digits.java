class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        ArrayList<Integer> list = new ArrayList<>();
        String digits = "123456789";
        int minL = String.valueOf(low).length();  
        int highL = String.valueOf(high).length();  
        for(int i = minL ; i <= highL; i++){
            for(int j = 0; j+i <= 9;j++){
                int num = Integer.parseInt(digits.substring(j,i+j));
                if(num >= low && num <= high){
                    list.add(num);
                }
            }
        }
        return list;
    }
}
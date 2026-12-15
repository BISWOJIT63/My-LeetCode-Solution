class Solution {
    public int[][] findFarmland(int[][] land) {
        ArrayList<int[]> list = new ArrayList<>();
        int r= 0;
        int c = 0;
        for(int i = 0; i < land.length; i++){
            for(int j = 0; j < land[i].length;j++){
                if(land[i][j] == 0 ||( i > 0 && land[i-1][j] == 1) || (j > 0 && land[i][j-1] == 1)){
                    continue;
                }
                r = i;
                c = j;
                while(r+1 < land.length && land[r+1][c] == 1) r++;
                while(c+1 < land[i].length && land[r][c+1] == 1) c++;
                list.add(new int[]{i,j,r,c});
            }
        }
        return list.toArray(new int[list.size()][]);
    }
}
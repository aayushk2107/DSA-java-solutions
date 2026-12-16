class Solution {
    public void setZeroes(int[][] matrix) {
        HashSet<List<List<Integer>>> set = new HashSet<>();
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                if(matrix[i][j] == 0){
                    List<List<Integer>> ans = new ArrayList<>();
                    List<Integer> ans1 = new ArrayList<>();
                    ans1.add(i);
                    ans1.add(j);
                    ans.add(ans1);
                    set.add(ans);
                }
            }
        }
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                List<List<Integer>> ans = new ArrayList<>();
                List<Integer> ans1 = new ArrayList<>();
                ans1.add(i);
                ans1.add(j);
                ans.add(ans1);
                if(set.contains(ans)){
                    for(int n = 0; n < matrix[i].length; n++){
                        matrix[i][n] = 0;
                    }
                    for(int m = 0; m < matrix.length; m++){
                        matrix[m][j] = 0;
                    }
                }
            }
        }
    }
}
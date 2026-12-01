class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
         List<Integer> list = new ArrayList<>();
        int i=0,j=0;
        while(i< matrix.length&&j< matrix[i].length&&matrix[i][j]!=200){
              while(j< matrix[i].length&&matrix[i][j]!=200){
                list.add(matrix[i][j]);
                matrix[i][j]=200;
                j++;
            }
            j--;
            i++;
            while(i< matrix.length&&matrix[i][j]!=200){
                list.add(matrix[i][j]);
                matrix[i][j]=200;
                i++;
            }
            i--;
            j--;
            System.out.println(" i: "+i+" j : "+j);
           while(j>=0&&matrix[i][j]!=200){
                list.add(matrix[i][j]);
                matrix[i][j]=200;
                j--;
            }
            j++;
            i--;
            while(i>=0&&matrix[i][j]!=200){
                list.add(matrix[i][j]);
                matrix[i][j]=200;
                i--;
            }
            i++;
            j++;
           
        }
        return list;
    }
}
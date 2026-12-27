class Solution {
    public void dfs(int[][] image,int row,int col,int oldcolor,int color){
        int n=image.length;
        int m=image[0].length;
        if(row<0 || row>=n || col<0 || col>=m || image[row][col]!=oldcolor){
            return;
        }
        image[row][col]=color;
        dfs(image,row+1,col,oldcolor,color);
        dfs(image,row-1,col,oldcolor,color);
        dfs(image,row,col+1,oldcolor,color);
        dfs(image,row,col-1,oldcolor,color);
        return;
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int oldcolor=image[sr][sc];
        if(color==image[sr][sc]){
            return image;
        }
        dfs(image,sr,sc,oldcolor,color);
        return image;
    }
}
class Solution {
    public boolean checkValidGrid(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        return helper(0,0,n,m,0,grid);
    }
    public boolean helper(int row,int column,int n,int m,int value,int[][]grid){
        if(row<0 ||column<0 || row>=n ||column>=m || grid[row][column]!=value )
        return false;
        if(value==(n*n)-1)
        return true;
        boolean c1,c2,c3,c4,c5,c6,c7,c8;
        c1=helper(row-2,column+1,n,m,value+1,grid);
        c2=helper(row-1,column+2,n,m,value+1,grid);
        c3=helper(row+1,column+2,n,m,value+1,grid);
        c4=helper(row+2,column+1,n,m,value+1,grid);
        c5=helper(row+2,column-1,n,m,value+1,grid);
        c6=helper(row+1,column-2,n,m,value+1,grid);
        c7=helper(row-1,column-2,n,m,value+1,grid);
        c8=helper(row-2,column-1,n,m,value+1,grid);
        return c1 ||c2 || c3 ||c4||c5||c6||c7||c8;

    }
}
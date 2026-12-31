class Solution {
    public boolean check(int row,int col,int n,char[][] board){
        //col
        int i=row;
        int j=col;

        while(--i>=0){
            if(board[i][j]=='Q') return false;
        }

        //right diagnoal
        i=row;
        j=col;

        while(--i>=0 && ++j<n) if(board[i][j]=='Q') return false;

        //left diagonal
        i=row;
        j=col;

        while(--i>=0 && --j>=0) if(board[i][j]=='Q') return false;

        return true;
    }
    public void solve(int row,int n,char[][] board,List<List<String>> ans){

        //base case
        if(n==row) {
            List<String> temp=new ArrayList<>();
            for(int i=0;i<n;i++) temp.add(new String(board[i]));
            ans.add(temp);
            return;
        }

        for(int col=0;col<n;col++){
            if(!check(row,col,n,board)) continue;
            board[row][col]='Q';
            solve(row+1,n,board,ans);
            board[row][col]='.';
         }
    }
    public List<List<String>> solveNQueens(int n) {
        char[][] board=new char[n][n];
        /*
        .q..
        ...q
        q...
        ..q.
        */
        List<List<String>> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='.';
            }
        }

        solve(0,n,board,ans);


        return ans;
    }
}

        
    

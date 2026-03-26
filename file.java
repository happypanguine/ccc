import java.io.*;
import java.util.*;

public class file {
    

    public static void main(String[] a)throws Exception{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        int x1=Integer.parseInt(st.nextToken())-1;
        int y1=Integer.parseInt(st.nextToken())-1;
        st=new StringTokenizer(br.readLine());
        int x2=Integer.parseInt(st.nextToken())-1;
        int y2=Integer.parseInt(st.nextToken())-1;
//haha comment
        boolean[][] v=new boolean[8][8];
        int[][] d=new int[8][8];
        ArrayDeque<int[]> q=new ArrayDeque<>();
        q.add(new int[]{x1,y1});
        v[x1][y1]=true;
// commetn
        int[] dx={1,1,2,2,-1,-1,-2,-2}; 
        int[] dy={2,-2,1,-1,2,-2,1,-1};

        while(!q.isEmpty()){
            int[] p = q.poll();
            int x=p[0],y=p[1];
            if(x==x2&&y==y2){
                System.out.println(d[x][y]);
                return;
            }
         // meaning ful coment   
        for(int k=0; k<8;k++){
            int nx=x+dx[k], ny=y+dy[k];
            if(nx>=0&&nx<8&&ny>=0&&ny<8&&!v[nx][ny]){
                v[nx][ny]=true;
                d[nx][ny]=d[x][y]+1;
                q.add(new int[]{nx,ny});
            }
        }
    }
}
}  




//test
//more space
//lag generator
//im not coding that
//test



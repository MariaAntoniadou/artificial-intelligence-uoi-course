//Maria Antoniadou AM: 5177
//Eleni Papazoglou AM: 5323
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Node implements Comparable<Node>{

    int[][] matrix = new int[3][3]; //pinakas gia thn katastash
    int parent ; //metablhth gonea
    int gn = 0; //gn kostos apo thn arxikh katastash
    List<Node> path = new ArrayList<>(); //lista gia katagrafh path
    //dhlwsh metavlhtv=wn gia tis kinhseis
    int up_box;
    int down_box;
    int left_box;
    int right_box;
    int diag_upL_box;
    int diag_upR_box;
    int diag_downL_box;
    int diag_downR_box;
    int iparent;
    int jparent;
    int hn=0; //hn kostos ektimhshs pros thn telikh katastash
    int en; //en synloiko kostos

    
    Node(int[][] matrix,int gn,int hn,int en,List<Node> path){
        this.matrix=matrix;
        this.gn=gn;
        this.hn=hn;
        this.en=en;
        if(path!= null){
            this.path = path;
        }else{
            this.path = new ArrayList<>();
        }

    }

    Node(int[][] matrix,int gn,List<Node> path){
        this.matrix=matrix;
        this.gn=gn;
        if(path!= null){
            this.path = path;
        }else{
            this.path = new ArrayList<>();
        }
    }


    public List<Node> get_path(){
        return path;
    }


    public int get_gn(){
        return gn;
    }
  
    public int get_en(){
        return en;
    }

    public void set_gn(int gn) {
        this.gn = gn;
    }

    public void set_en(int en) {
        this.en = en;
    }


     
    public int[][] getMatrix(){
        return matrix;
    }
    //Bohthikh sinarthsh gia antallagh stoixeiwn se enan pinaka
    private void swap(int[][] array, int i1, int j1, int i2, int j2)
    {
        int t = array[i1][j1];
        array[i1][j1]=array[i2][j2];
        array[i2][j2]=t;
    }
    //get method gia ton gonea kai tis theseis tou 
    public int get_parent(){
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                if(matrix[i][j]==0){
                    parent = matrix[i][j];
                    iparent=i;
                    jparent=j;
                }
            }
        }
        return parent;
    }

    
    //sinartisi gia thn kinhsh pros ta panw
    public int[][] getUp_box(){
        int[][] state = new int[3][3];
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                state[i][j] = matrix[i][j];
            }
        }
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                if(iparent==0)
                {
                    up_box=-1;
                }
                else if(i==iparent && j==jparent)
                {
                    up_box = state[i-1][j];
                    swap(state,i,j,i-1,j);
                }
            }
        }
        return state;
    }
    //sinartisi gia thn kinhsh pros ta katw
    public int[][] getDown_box(){
        int[][] state = new int[3][3];
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                state[i][j] = matrix[i][j];
            }
        }
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                if(iparent==2)
                {
                    down_box = -1;
                }
                else if(i==iparent && j==jparent)
                {
                   down_box = state[i+1][j];
                   swap(state,i,j,i+1,j);
                   
                }
            }
        }

        return state;
    }
    //sinartisi gia thn kinhsh pros ta aristera
    public int[][] getLeft_box(){
        int[][] state = new int[3][3];
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                state[i][j] = matrix[i][j];
            }
        }
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                if(jparent==0)
                {
                    left_box=-1;
                }
                else if(i==iparent && j==jparent)
                {
                    left_box=state[i][j-1];
                    swap(state,iparent,jparent,i,j-1);

                }
            }
        }
        return state;
    }
    //sinartisi gia thn kinhsh pros ta dexia
    public int[][] getRight_box(){
        int[][] state = new int[3][3];
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                state[i][j] = matrix[i][j];
            }
        }
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                if(jparent==2)
                {
                    right_box=-1;
                }
                else if(i==iparent && j==jparent)
                {
                    right_box=state[i][j+1];
                    swap(state,iparent,jparent,i,j+1);

                }
            }
        }
        return state;
    }

    //sinartisi gia thn kinhsh pros ta panw aristera
    public int[][] getDiag_upL_box(){
        int[][] state = new int[3][3];
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                state[i][j] = matrix[i][j];
            }
        }
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                if(iparent==0 || jparent==0)
                {
                    diag_upL_box=-1;
                }
                else if(i==iparent && j==jparent) 
                {
                    diag_upL_box=state[i-1][j-1];
                    swap(state,iparent,jparent,i-1,j-1);

                }
            }
        }
        return state;
    }
    //sinartisi gia thn kinhsh pros ta panw dexia 
    public int[][] getDiag_upR_box(){
        int[][] state = new int[3][3];
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                state[i][j] = matrix[i][j];
            }
        }
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                if(iparent==0 || jparent==2)
                {
                    diag_upR_box = -1;
                }
                else if(i==iparent && j==jparent)
                {
                    diag_upR_box=state[i-1][j+1];
                    swap(state,iparent,jparent,i-1,j+1);

                }
            }
        }
        return state;
    }
    //sinartisi gia thn kinhsh pros ta katw aristera 
    public int[][] getDiag_downL_box(){
        int[][] state = new int[3][3];
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                state[i][j] = matrix[i][j];
            }
        }
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                if(iparent==2 || jparent==0)
                {
                    diag_downL_box=-1;
                }
                else if(i==iparent && j==jparent)
                {
                    diag_downL_box=state[i+1][j-1]; 
                    swap(state,iparent,jparent,i+1,j-1);

                }
            }
        }
        return state;
    }
    //sinartisi gia thn kinhsh pros ta katw dexia
    public int[][] getDiag_downR_box(){
        int[][] state = new int[3][3];
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                state[i][j] = matrix[i][j];
            }
        }
        for(int i=0 ; i<3; i++){
            for(int j=0; j<3; j++){
                if(iparent==2 || jparent==2)
                {
                    diag_downR_box=-1;
                }
                else if(i==iparent && j==jparent)
                {
                    diag_downR_box=state[i+1][j+1];
                    swap(state,iparent,jparent,i+1,j+1);

                }
            }
        }
        return state;
    }
    
    public void setMatrix(int[][] matrix) {
        this.matrix = matrix;
    }
    //sinarthsh gia sygkrisi duo antikeimenwn Node gia isothta
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Node other = (Node) obj;
        return Arrays.deepEquals(this.matrix, other.matrix);

    }
    //Synarthsh gia sygkrisi duo antikeimenwn Node gia taxinomisi
    @Override
    public int compareTo(Node n) {
        if(gn < n.get_gn()){
            return -1;
        }else{
            return 1;
        }
    }

    

    



}
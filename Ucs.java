//Maria Antoniadou AM: 5177
//Eleni Papazoglou AM: 5323

import java.util.PriorityQueue;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class Ucs{

    int[][] InitialMatrix = new int[3][3];
    int[][] goalMatrix = {{6,5,4},{7,0,3},{8,1,2}};
    List<Node> neighbors = new ArrayList<>();
    PriorityQueue<Node> MA = new PriorityQueue<Node>();
    Node currentNode;
    List<Node> exNodes = new ArrayList<>();
    Node parent_Node;
    int parent;
    int gn = 0;
    int[][] up_box = new int[3][3];
    int[][] down_box = new int[3][3];
    int[][] left_box = new int[3][3];
    int[][] right_box = new int[3][3];
    int[][] diag_upL_box = new int[3][3];
    int[][] diag_upR_box = new int[3][3];
    int[][] diag_downL_box = new int[3][3];
    int[][] diag_downR_box = new int[3][3];
    int current_gn;
    int num_of_expansions=0; //arithmos epektasewn

    
    

    Ucs(int[][] InitialMatrix){
        this.InitialMatrix=InitialMatrix;
        parent_Node = new Node(InitialMatrix,0,null);
        parent_Node.setMatrix(InitialMatrix);
        currentNode=parent_Node;
    }

    //methodos poy vriskei kai apothikeyei toys geitones tou trxontos pianaka  
    public void checkNeighbors(Node node){
        parent = node.get_parent();  //vriskw ton gonea toy trexontos pinaka
        //vriskw ton panw geitona an exei kai ton prostheto sthn lista
        up_box = node.getUp_box();  
        if(!Arrays.deepEquals(up_box, currentNode.getMatrix())){
            List<Node> up_List = new ArrayList<>(currentNode.get_path());  
            up_List.add(currentNode);
            Node up_node = new Node(up_box,(currentNode.get_gn())+1,up_List);
            neighbors.add(up_node);
        }
        //vriskw ton katw  geitona an exei kai ton prostheto sthn lista
        down_box = node.getDown_box();
        if(!Arrays.deepEquals(down_box, currentNode.getMatrix())){
            List<Node> down_List = new ArrayList<>(currentNode.get_path());
            down_List.add(currentNode);
            Node down_node = new Node(down_box,currentNode.get_gn()+1,down_List);
            neighbors.add(down_node);
        }
        //vriskw ton aristero geitona an exei kai ton prostheto sthn lista
        left_box = node.getLeft_box();
        if((!Arrays.deepEquals(left_box, currentNode.getMatrix()))){
            List<Node> left_List = new ArrayList<>(currentNode.get_path());
            left_List.add(currentNode);
            Node left_node = new Node(left_box,currentNode.get_gn()+1,left_List);
            neighbors.add(left_node);
        }
        //vriskw ton dexio geitona an exei kai ton prostheto sthn lista
        right_box = node.getRight_box();
        if((!Arrays.deepEquals(right_box, currentNode.getMatrix()))){
            List<Node> right_List = new ArrayList<>(currentNode.get_path());
            right_List.add(currentNode);
            Node right_node = new Node(right_box,currentNode.get_gn()+1,right_List);
            neighbors.add(right_node);
        }
        //vriskw ton katw aristera diagwnio geitona an exei kai ton prostheto sthn lista
        diag_downL_box = node.getDiag_downL_box();
        if(!Arrays.deepEquals(diag_downL_box, currentNode.getMatrix())){
            List<Node> downL_List = new ArrayList<>(currentNode.get_path());
            downL_List.add(currentNode);
            Node diag_downL_node = new Node(diag_downL_box,currentNode.get_gn()+1,downL_List);
            neighbors.add(diag_downL_node);
        }
        //vriskw ton katw dexia diagwnio geitona an exei kai ton prostheto sthn lista
        diag_downR_box = node.getDiag_downR_box();
        if(!Arrays.deepEquals(diag_downR_box, currentNode.getMatrix())){
            List<Node> downR_List = new ArrayList<>(currentNode.get_path());
            downR_List.add(currentNode);
            Node diag_downR_node = new Node(diag_downR_box,currentNode.get_gn()+1,downR_List);
            neighbors.add(diag_downR_node);
        }
        //vriskw ton panw aristera geitona an exei kai ton prostheto sthn lista
        diag_upL_box = node.getDiag_upL_box();
        if(!Arrays.deepEquals(diag_upL_box, currentNode.getMatrix())){
            List<Node> upL_List = new ArrayList<>(currentNode.get_path());
            upL_List.add(currentNode);
            Node diag_upL_node = new Node(diag_upL_box,currentNode.get_gn()+1,upL_List);
            neighbors.add(diag_upL_node);
        }//vriskw ton panw dexia geitona an exei kai ton prostheto sthn lista
        diag_upR_box = node.getDiag_upR_box();
        if(!Arrays.deepEquals(diag_upR_box, currentNode.getMatrix())){
            List<Node> upR_List = new ArrayList<>(currentNode.get_path());
            upR_List.add(currentNode);
            Node diag_upR_node = new Node(diag_upR_box,currentNode.get_gn()+1,upR_List);
            neighbors.add(diag_upR_node);

        }current_gn = currentNode.get_gn();
    }

    
    //methodos gia lysh toy 8 puzzle me ton algorithmo ucs
    public void Ucs_Solution(){
        MA.add(parent_Node);  //bazei sto metopo anazhthshs ton initial
        while (!MA.isEmpty()) {
            currentNode = MA.poll(); //mpainei sto MA kai pairnei to node me to mikrotero gn
            exNodes.add(currentNode); //prosthetei ayto poy ebgale apo to MA sth lista me toys komvoys poy exereynhsame
            
            if(checkGoal()){ // elegxei an eftasa sthn telikh katastash
                System.out.println("Expanded nodes: "+ num_of_expansions);
                System.out.println("Path to solution: ");
                printPath(currentNode.get_path()); //ektypvnv to monopati pros thn lysh
                for(int i = 0; i < 3; i++){
                    for(int j = 0; j < 3; j++){
                        System.out.print(currentNode.getMatrix()[i][j]+" ");
                    }System.out.println(" ");
                }System.out.println(" ");
                break;
            }else{
                checkNeighbors(currentNode); //elegxei toys geitones toy trexontos komvoy
                for (Node n: neighbors) {
                    if(exNodes.contains(n) == false) {  // an den einai exereynhmenos komvos
                        if (MA.contains(n) == false) { // an den einai hdh sto metopo anazhthshs
                            MA.add(n); // ton prosthetei sto MA
                            num_of_expansions++; // +1 komboys poy exereynhthhke
                        }
                    }
                }
                neighbors.clear(); //adeiazei thn lista 
            }
        }
        if(MA.isEmpty()){
            System.out.println("The initial state is the goal state!");
        }
    }
    //methodos gai ektypvsh toy monopatioy pros thn lysh
    public void printPath(List<Node> path) {
        for (Node node : path) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(node.getMatrix()[i][j] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    //methodos poy tsekarei an eftasa sthn telikh katastash 
    public boolean checkGoal(){
        int[][] t = currentNode.getMatrix();
        boolean equals = true;
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (t[i][j] != goalMatrix[i][j]) { //elegxos an einai idios me ton teliko pinaka 
                    equals = false; 
                    break; 
                }
            }
            if (!equals) {
                break;  //termatizv to for an dei diagora
            }
        }
        if (equals) {
            System.out.println("Goal achieved with cost g(n): " + currentNode.get_gn()); //typwnei to kostos 
        }
        return equals; 
        

    } 
}
//Maria Antoniadou AM: 5177
//Eleni Papazoglou AM: 5323
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Comparator;


public class Astar{

    PriorityQueue<Node> MA = new PriorityQueue<>(Comparator.comparingInt(Node::get_en));
    List<Node> exNodes = new ArrayList<>();
    int[][] InitialMatrix = new int[3][3];
    int[][] goalMatrix = {{6,5,4},{7,0,3},{8,1,2}};
    //oura proteraiothtas gia apothikeysh ton geitonikon kombon
    PriorityQueue<Node> neighbors = new PriorityQueue<Node>();
    //Metavlites gia apothikeusi twn kinhswvn tou pinaka
    int[][] up_box = new int[3][3];
    int[][] down_box = new int[3][3];
    int[][] left_box = new int[3][3];
    int[][] right_box = new int[3][3];
    int[][] diag_upL_box = new int[3][3];
    int[][] diag_upR_box = new int[3][3];
    int[][] diag_downL_box = new int[3][3];
    int[][] diag_downR_box = new int[3][3];
    int current_en;
    int current_gn;
    int gn=0;
    int hn;
    int en;
    //trechon kombos
    Node currentNode;
    int parent;
    Node parent_Node;
    //metriths gia ton arithmo epektaseon
    int num_of_expansions=0;


    Astar(int[][] InitialMatrix){
        this.InitialMatrix=InitialMatrix;
        parent_Node = new Node(InitialMatrix,gn,hn,en,null);
        parent_Node.setMatrix(InitialMatrix);
        currentNode=parent_Node;


    }

    //euretikh synarthsh gia ypologismo tou arithmou twn plakidiwn pou den einai sth swsth thesh 
    public int heuristic(int[][] matrix,int[][] goalMatrix){
        int h=0;
        for(int i=0; i<3 ; i++){
            for(int j=0; j<3; j++){
                if (matrix[i][j] != 0 && matrix[i][j] != goalMatrix[i][j]) {
                    h++;
                }
            }
        }
        return h;

    }

    //sinarthsh gia elegxo kai dhmiourgia olwn twn dynatwn geitwnikwn kombwn enos kombou
    public void checkNeighbors(Node node){
        parent = node.get_parent();
        //elegxos ths kinhshs panw
        up_box = node.getUp_box();
        if(!Arrays.deepEquals(up_box, currentNode.getMatrix())){
            List<Node> up_List = new ArrayList<>(currentNode.get_path());  
            up_List.add(currentNode);

            int hn = heuristic(up_box,goalMatrix);
            Node up_node = new Node(up_box,(currentNode.get_gn())+1, hn, hn+(currentNode.get_gn()),up_List);
            up_node.set_en(hn + (currentNode.get_gn() + 1));
            neighbors.add(up_node);
            
        } 
        //elegxos ths kinhsh katw
        down_box = node.getDown_box();
        if(!Arrays.deepEquals(down_box, currentNode.getMatrix())){
            List<Node> down_List = new ArrayList<>(currentNode.get_path());
            down_List.add(currentNode);
            int hn = heuristic(down_box,goalMatrix);
            Node down_node = new Node(down_box,currentNode.get_gn()+1,hn,hn+currentNode.get_gn(),down_List);
            down_node.set_en(hn + (currentNode.get_gn() + 1));
            neighbors.add(down_node);
           
        }
        //elegxos ths kinhshs aristera
        left_box = node.getLeft_box();
        if((!Arrays.deepEquals(left_box, currentNode.getMatrix()))){
            List<Node> left_List = new ArrayList<>(currentNode.get_path());
            left_List.add(currentNode);
            int hn = heuristic(left_box,goalMatrix);
            Node left_node = new Node(left_box,currentNode.get_gn()+1,hn,hn+currentNode.get_gn(),left_List);
            left_node.set_en(hn + (currentNode.get_gn() + 1));
            neighbors.add(left_node);
            
        }
        //elegxos ths kinhshs dexia
        right_box = node.getRight_box();
        if((!Arrays.deepEquals(right_box, currentNode.getMatrix()))){
            List<Node> right_List = new ArrayList<>(currentNode.get_path());
            right_List.add(currentNode);
            int hn = heuristic(right_box,goalMatrix);
            Node right_node = new Node(right_box,currentNode.get_gn()+1,hn,hn+currentNode.get_gn(),right_List);
            right_node.set_en(hn + (currentNode.get_gn() + 1));
            neighbors.add(right_node);
           
        }
        //elegxos ths kinhshs katw aristera
        diag_downL_box = node.getDiag_downL_box();
        if(!Arrays.deepEquals(diag_downL_box, currentNode.getMatrix())){
            List<Node> downL_List = new ArrayList<>(currentNode.get_path());
            downL_List.add(currentNode);
            int hn = heuristic(diag_downL_box,goalMatrix);
            Node diag_downL_node = new Node(diag_downL_box,currentNode.get_gn()+1,hn,hn+currentNode.get_gn(),downL_List);
            diag_downL_node.set_en(hn + (currentNode.get_gn() + 1));
            neighbors.add(diag_downL_node);
           
        }
         //elegxos ths kinhshs katw dexia
        diag_downR_box = node.getDiag_downR_box();
        if(!Arrays.deepEquals(diag_downR_box, currentNode.getMatrix())){
            List<Node> downR_List = new ArrayList<>(currentNode.get_path());
            downR_List.add(currentNode);
            int hn = heuristic(diag_downR_box,goalMatrix);
            Node diag_downR_node = new Node(diag_downR_box,currentNode.get_gn()+1,hn,hn+currentNode.get_gn(),downR_List);
            diag_downR_node.set_en(hn + (currentNode.get_gn() + 1));
            neighbors.add(diag_downR_node);
           
        }
         //elegxos ths kinhshs panw aristera
        diag_upL_box = node.getDiag_upL_box();
        if(!Arrays.deepEquals(diag_upL_box, currentNode.getMatrix())){
            List<Node> upL_List = new ArrayList<>(currentNode.get_path());
            upL_List.add(currentNode);
            int hn = heuristic(diag_upL_box,goalMatrix);
            Node diag_upL_node = new Node(diag_upL_box,currentNode.get_gn()+1,hn,hn+currentNode.get_gn(),upL_List);
            diag_upL_node.set_en(hn + (currentNode.get_gn() + 1));
            neighbors.add(diag_upL_node);
            
        }
         //elegxos ths kinhshs panw dexia
        diag_upR_box = node.getDiag_upR_box();
        if(!Arrays.deepEquals(diag_upR_box, currentNode.getMatrix())){
            List<Node> upR_List = new ArrayList<>(currentNode.get_path());
            upR_List.add(currentNode);
            int hn = heuristic(diag_upR_box,goalMatrix);
            Node diag_upR_node = new Node(diag_upR_box,currentNode.get_gn()+1,hn,hn+currentNode.get_gn(),upR_List);
            diag_upR_node.set_en(hn + (currentNode.get_gn() + 1));
            neighbors.add(diag_upR_node);
        }
        current_en=currentNode.get_en();
        

    }


    //sinartish algorithmou astar
    public void Astar_Solution(){
        MA.add(parent_Node); //prothetei ton arxiko kombo stin oura
        while (true) { 
            currentNode = MA.poll(); //pairnei ton kombo me to mikrotero en apo thn oure
            exNodes.add(currentNode); //prosthetei ton kombo sthn lista twn expanded nodes
            //elegxei anh o rexon kombos einai h telikh katastash
            if(checkGoal()){            
                System.out.println("Expanded nodes: "+ num_of_expansions);
                
                System.out.println("Path to solution: ");
                printPath(currentNode.get_path());
                for(int i = 0; i < 3; i++){
                    for(int j = 0; j < 3; j++){
                        System.out.print(currentNode.getMatrix()[i][j]+" ");
                    }System.out.println(" ");
                }System.out.println(" ");
                break;
            }else{
                checkNeighbors(currentNode); //dhmiourgei tous geitonikous kombous gia ton current node
                for (Node n: neighbors) {
                    num_of_expansions++; //auxanei ton metrhth epektasewn
                }
                
                //vriskei ton kombo me to mikrotero en apo tous geitonikous kombous
                currentNode = neighbors.stream().min(Comparator.comparingInt(Node::get_en)).orElse(null); 
                MA.add(currentNode); //prosthetei ton kombo sthn oura
                neighbors.clear(); //katharizei thn lista twn neighbors

            }
        }
    }


//sinarthsh gia ektypwsh tou path pros thn lysh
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
    //sinarthsh elegxou telikhs katastashs
    public boolean checkGoal(){
        int[][] t = currentNode.getMatrix();
        boolean equals = true;
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (t[i][j] != goalMatrix[i][j]) {
                    equals = false; 
                    break; 
                }
            }
            if (!equals) {
                break; 
            }
        }
        //an o cuurant node einai o goal state ,typwnei mhnyhata
        if (equals) {
            if(num_of_expansions == 0){
                System.out.println("The initial state is the goal state!");
            }
            System.out.println("Goal achieved with cost g(n): " + currentNode.get_gn());
        }
        return equals;
        

    } 






}
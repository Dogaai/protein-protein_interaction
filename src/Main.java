import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GraphInterface graph = new Graph();
        Scanner scanner = new Scanner(System.in);


        boolean continueProgram=true;
        while(continueProgram){
            System.out.println("-------MENU-------");
            System.out.println("1-Load graph");
            System.out.println("2-Search protein by id");
            System.out.println("3-Check if two proteins have interaction");
            System.out.println("4-Find the most confident path between two proteins");
            System.out.println("5-Calculate the basic graph metrics");
            System.out.println("6-BF and DF Traverse by specifying the origin protein");
            System.out.println("PLEASE LOAD GRAPH FIRST (option 1)");

            System.out.println("Please enter a number according to the menu");
            int input= scanner.nextInt();
            scanner.nextLine();
            switch (input){
                case 1:
                    System.out.print("Enter a confidence score treshold(0.0-1.0): ");
                    double treshold = scanner.nextDouble();
                    scanner.nextLine();
                    graph.loadGraph("9606.protein.links.v12.0.txt",treshold);

                    break;
                case 2:
                    System.out.print("Enter a proteinID: ");
                    String proteinID=scanner.nextLine();

                    Protein protein=graph.findProteinID(proteinID);
                    if(protein!=null){
                        System.out.println("protein found: "+protein.getId());
                    }
                    else{
                        System.out.println("protein not found");
                    }

                    break;
                case 3:
                    System.out.println("enter first protein: ");
                    String protein1=scanner.nextLine();
                    System.out.println("enter second protein: ");
                    String protein2=scanner.nextLine();

                    System.out.println(graph.hasInteraction(protein1,protein2) ?"interaction exists" : "no interaction");

                    break;
                case 4:
                    System.out.println("source protein: ");
                    String source=scanner.nextLine();
                    System.out.println("target protein: ");
                    String target=scanner.nextLine();
                    graph.findMostConfidentPath1(source,target);
                    break;
                case 5:
                    System.out.println("Vertex count: "+graph.vertexCount());
                    System.out.println("Edge count: "+graph.edgeCount());
                    System.out.println("Average Degree: "+graph.averageDegree());
                    System.out.println("Reciprocity: "+graph.Reciprocity());


                    break;
                case 6:
                    System.out.println("enter start protein");
                    String startp=scanner.nextLine();
                    System.out.println("Breadt-First Traversal: ");
                    graph.BFS(startp);
                    System.out.println();
                    System.out.println("Depth-First Traversal: ");
                    graph.DFS(startp);
                    break;
                case 7://if you want see as in the sample output

                    System.out.print("Enter a confidence score treshold(0.0-1.0): ");
                    double treshold2 = scanner.nextDouble();
                    long start = System.currentTimeMillis();

                    graph.loadGraph("9606.protein.links.v12.0.txt", treshold2);
                    graph.prepareGraph();

                    long end = System.currentTimeMillis();

                    System.out.println("Graph Load Time = " + (end - start) + " ms");
                    break;

                default:
                    System.out.println("invalid input");
            }

            System.out.println("Do you want to continue(Y/N)");
            String answer=scanner.nextLine();
            if(answer.equalsIgnoreCase("N")){
                continueProgram=false;
            }

        }


    }
}
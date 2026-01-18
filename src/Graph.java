import java.util.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;

public class Graph implements GraphInterface{
    private List<Protein> vertices;
    private List<Interaction> edges ;
    public Graph(){
        this.vertices = new ArrayList<>();
        this.edges = new ArrayList<>();

    }

    @Override
    public int edgeCount(){
        return edges.size();
    }

    @Override
    public int vertexCount(){
        List<String> tempList = new ArrayList<>();//temporary list to hold vertex count by Id
        for(Interaction i : edges){
            if(!tempList.contains(i.getSourceId())){
                tempList.add(i.getSourceId());
            }

            if(!tempList.contains(i.getTargetId())){
                tempList.add(i.getTargetId());
            }
        }
        return tempList.size();
    }
    public List<String> AllProteinID(){
        List<String> all_ids = new ArrayList<>();
        for(Interaction i: edges){
            if(!all_ids.contains(i.getSourceId())){
                all_ids.add(i.getSourceId());

            }
            if(!all_ids.contains(i.getTargetId())){
                all_ids.add(i.getTargetId());
            }
        }
        return all_ids;

    }

    @Override
    public double averageDegree(){//average degree is edge count/vertice count
        int vertex_Count = vertexCount();
        if(vertex_Count==0){
            return 0.0;
        }
        double average_Degree =(double) edgeCount() / vertex_Count;
        return average_Degree;
    }

    public List<String> getNeighbors(String proteinId){//gets the ID of a protein and returns all neighbors of it
        List<String> neighbor = new ArrayList<>();
        for(Interaction i: edges){
            if(i.getSourceId().equals(proteinId)){
                neighbor.add(i.getTargetId());
            }
        }
        return neighbor;
    }

    @Override
    public Protein findProteinID(String id){//finding protein by ID
        for(Protein p: vertices){
            if(p.getId().equals(id)){
                return p;
            }
        }
        return null;
    }

    @Override
    public boolean hasInteraction(String first_id,String second_id){
        for(Interaction i:edges){
            if(i.getSourceId().equals(first_id)&&i.getTargetId().equals(second_id)){
                return true;
            }
        }
        return false;
    }


    @Override
    public double Reciprocity(){//it calculates how much two direction of an interaction occurs
        if(edges.isEmpty()){
            return 0.0;

        }
        int two_direction_count=0;
        for(Interaction i : edges){
            String A = i.getSourceId();
            String B = i.getTargetId();
            if(hasInteraction(B,A)){
                two_direction_count++;
            }
        }
        return (double) two_direction_count / edges.size();//if it has reciprocity divide into all edge count it must give value between 0 and 1

    }

    @Override
    public void loadGraph(String filePath, double treshold){
        try(BufferedReader br = new BufferedReader(new FileReader(filePath))){
            String line;
            br.readLine();
            while((line = br.readLine()) != null){
                String[] parts = line.split(" ");
                String first_protein = parts[0];
                String second_protein = parts[1];
                int score = Integer.parseInt(parts[2]);
                double resized_score = score /1000.0;

                if(resized_score>= treshold){
                    Interaction interaction = new Interaction(first_protein,second_protein,score);


                    if (findProteinID(first_protein) == null) {
                        vertices.add(new Protein(first_protein));
                    }
                    if (findProteinID(second_protein) == null) {
                        vertices.add(new Protein(second_protein));
                    }
                    //

                    edges.add(interaction);
                }
            }
            System.out.println("Graph succesfully loaded.Size of edges: " +edges.size());
            System.out.println("Vertex count: "+vertexCount());
        }catch(IOException e){
            System.out.println("Error reading the file"+ e.getMessage());
        }
    }

    @Override
    public void BFS(String origin_node){
        List<String> visited = new ArrayList<>();
        Queue<String> queue = new LinkedList<>();
        visited.add(origin_node);
        queue.add(origin_node);
        while(!queue.isEmpty()){
            String current = queue.poll();
            System.out.print(current +" ->");
            for(String neighbor : getNeighbors(current)){
                if(!visited.contains(neighbor)){
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }

        }
    }

    @Override
    public void DFS(String origin_node){
        List<String> visited = new ArrayList<>();
        Stack<String> stack = new Stack<>();
        stack.push(origin_node);
        while(!stack.isEmpty()){
            String current = stack.pop();
            if(!visited.contains(current)){
                visited.add(current);
                System.out.print(current+" ->");
                for(String neighbor : getNeighbors(current)){
                    if(!visited.contains(neighbor)){
                        stack.push(neighbor);
                    }
                }
            }
        }

    }


    private double getConfidenceScore(String source, String target){
        for(Interaction i: edges){
            if(i.getSourceId().equals(source)&&i.getTargetId().equals(target)){
                return i.getConfidence_Score();
            }
        }
        return 0.0;
    }

    private int getRawScore(String from, String to){
        for(Interaction i: edges){
            if(i.getSourceId().equals(from)&&i.getTargetId().equals(to)){
                return i.getRawScore();
            }

        }
        return 0;
    }





    @Override
    public void findMostConfidentPath1(String sourceID, String targetID) {

        Protein source = findProteinID(sourceID);
        Protein target = findProteinID(targetID);

        if (source == null || target == null) {
            System.out.println("Protein not found");
            return;
        }


        Map<String, Integer> level = new HashMap<>();
        Queue<String> queue = new LinkedList<>();

        level.put(sourceID, 0);
        queue.add(sourceID);

        //for short path
        while (!queue.isEmpty()) {
            String u = queue.poll();
            int lu = level.get(u);

            for (String v : getNeighbors(u)) {
                if (!level.containsKey(v)) {
                    level.put(v, lu + 1);
                    queue.add(v);
                }
            }
        }

        if (!level.containsKey(targetID)) {
            System.out.println("Path could not be found");
            return;
        }

        int shortestLength = level.get(targetID);


        //best score between short paths
        Map<String, Integer> bestScore = new HashMap<>();
        Map<String, String> parent = new HashMap<>();

        for (String id : AllProteinID()) {
            bestScore.put(id, Integer.MIN_VALUE);
        }
        bestScore.put(sourceID, 0);

        for (int d = 0; d < shortestLength; d++) {
            for (String u : level.keySet()) {
                if (level.get(u) != d) continue;
                if (bestScore.get(u) == Integer.MIN_VALUE) continue;

                for (Interaction e : edges) {
                    if (!e.getSourceId().equals(u)) continue;

                    String v = e.getTargetId();
                    if (!level.containsKey(v)) continue;
                    if (level.get(v) != d + 1) continue;

                    int candidate = bestScore.get(u) + e.getRawScore();

                    if (candidate > bestScore.get(v)) {
                        bestScore.put(v, candidate);
                        parent.put(v, u);
                    }
                }
            }
        }


        LinkedList<String> path = new LinkedList<>();
        String step = targetID;

        while (step != null) {
            path.addFirst(step);
            step = parent.get(step);
        }


        System.out.println("Most Confident path (The shortest path with the maximum of total edge weight)");
        System.out.println("Cost = " + bestScore.get(targetID));

        for (int i = 0; i < path.size(); i++) {
            System.out.println((i + 1) + "- " + path.get(i));
        }


    }


    @Override
    public void prepareGraph() {

        for (String id : AllProteinID()) {
            getNeighbors(id);
        }
    }

}

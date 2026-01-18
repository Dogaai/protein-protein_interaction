public interface GraphInterface {
    void loadGraph(String filename,double threshold);
    void prepareGraph();

    int vertexCount();
    int edgeCount();
    double averageDegree();
    double Reciprocity();

    Protein findProteinID(String proteinID);
    boolean hasInteraction(String protein1,String protein2);

    void BFS(String startProteinID);
    void DFS(String startProteinID);

    void findMostConfidentPath1(String source,String target);

}

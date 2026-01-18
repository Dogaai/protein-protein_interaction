public class Protein implements VertexInterface {
    private String id;
    private String name;
    private double distance;
    private boolean visited;
    private Protein parent;

    public Protein(String id){
        this.id = id;

    }

    @Override
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public boolean isVisited() {
        return visited;
    }

    public void setVisited(boolean visited) {
        this.visited = visited;
    }

    public Protein getParent() {
        return parent;
    }

    public void setParent(Protein parent) {
        this.parent = parent;
    }
}

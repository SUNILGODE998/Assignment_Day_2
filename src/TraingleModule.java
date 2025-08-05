public class TraingleModule {
    private String title;
    private int durationHrs;

    public TraingleModule(String title, int durationHrs) {
        this.title = title;
        this.durationHrs = durationHrs;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationHrs() {
        return durationHrs;
    }

//    public void showDetails(){
//        System.out.println("Titles:"+title+" | "+" Duration: "+durationHrs);
//
//    }

    @Override
    public String toString() {
        return "TraingleModule{" +
                "title='" + title + '\'' +
                ", durationHrs=" + durationHrs +
                '}';
    }
}

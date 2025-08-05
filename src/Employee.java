public class Employee {

    private String id;
    private String name;
    private String department;
    private int Base;
    private int rating;
    private TraingleModule training;

//    public int getBase() {
//        return Base;
//    }
//
//    public void setBase(int base) {
//        Base = base;
//    }
//
//    public int getRating() {
//        return rating;
//    }
//
//    public void setRating(int rating) {
//        this.rating = rating;
//    }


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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Employee(int base, int rating, TraingleModule training) {
        Base = base;
        this.rating = rating;
        this.training = training;
    }

    public TraingleModule getTraining() {
        return training;
    }

    public void setTraining(TraingleModule training) {
        this.training = training;
    }

    public void showDetails() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Base:" + Base);
        System.out.println("Rating: " + rating);
        System.out.println();
        System.out.println(training);
    }

    public boolean validate() {
        if (id.length() != 5) {
            return false;
        }
        for (char o : id.toCharArray()) {
            if (!Character.isDigit(o)) {
                return false;

            }

        }
        return true;
    }
}











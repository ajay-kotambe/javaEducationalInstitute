class Student {
    private final int STIPEND = 100;;
    private int studentId;
    private int aggregateMarks;

    public double calculateTotalStipend() {

        if (this.aggregateMarks >= 85 && this.aggregateMarks < 90) {
            return this.STIPEND + 10;
        } else if (this.aggregateMarks >= 90 && this.aggregateMarks < 95) {
            return this.STIPEND + 15;
        } else if (this.aggregateMarks >= 95 && this.aggregateMarks <= 100) {
            return this.STIPEND + 20;
        } else {
            return this.STIPEND;
        }
    }

    // ! getters started from here...
    public int getSTIPEND() {
        return this.STIPEND;
    }

    public int getStudentId() {
        return this.studentId;
    }

    public int getAggregateMarks() {
        return this.aggregateMarks;
    }

    // ! setters started from here...
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setAggregateMarks(int aggregateMarks) {
        this.aggregateMarks = aggregateMarks;
    }

}
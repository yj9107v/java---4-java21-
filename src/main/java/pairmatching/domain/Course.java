package pairmatching.domain;

public enum Course {

    BACKEND("백엔드"),
    FRONTEND("프론트엔드");

    private String name;

    Course(String name) {
        this.name = name;
    }

    public static Course findCourse(String name) {
        if (BACKEND.name.equals(name)) return BACKEND;
        return FRONTEND;
    }
}

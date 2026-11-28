class Teacher {
    void teach() {
        System.out.println("Teacher is teaching");
    }
}

class Department {
    Teacher t;

    Department(Teacher t) {
        this.t = t;
    }

    void work() {
        t.teach();
    }
}

class Main {
    void _main() {
        Teacher t = new Teacher();

        Department d = new Department(t);
        d.work();
    }
}

public class Aggregation {
    public static void main(String[] args) {
        // week coupling between class. it mean class b destory a serives
        Main amain = new Main();  
        amain._main();
    }
}

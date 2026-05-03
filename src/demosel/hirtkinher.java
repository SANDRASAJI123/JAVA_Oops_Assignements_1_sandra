package demosel;

class Course {
    void courseInfo() {
        System.out.println("All courses are academic programs");
    }
}

class Science extends Course {
    void scienceInfo() {
        System.out.println("Science includes Physics, Chemistry, Biology");
    }
}

class Commerce extends Course {
    void commerceInfo() {
        System.out.println("Commerce includes Accounts, Economics, Business Studies");
    }
}

class Arts extends Course {
    void artsInfo() {
        System.out.println("Arts includes History, Literature, Political Science");
    }
}

public class hirtkinher {
    public static void main(String[] args) {

        Science s = new Science();
        s.courseInfo();
        s.scienceInfo();

        Commerce c = new Commerce();
        c.courseInfo();
        c.commerceInfo();

        Arts a = new Arts();
        a.courseInfo();
        a.artsInfo();
    }
}
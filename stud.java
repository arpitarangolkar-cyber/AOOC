class StudentMarks {
    public static void main(String[] args) {

        int marks[] = {87, -1, 12, 40, 95};

        // First mark grade using if-else
        int m = marks[0];

        if(m >= 90)
            System.out.println("Grade A");
        else if(m >= 75)
            System.out.println("Grade B");
        else if(m >= 50)
            System.out.println("Grade C");
        else
            System.out.println("Grade D");

        // Grade using switch case
        switch(m / 10) {
            case 10:
            case 9:
                System.out.println("Excellent");
                break;
            case 8:
            case 7:
                System.out.println("Very Good");
                break;
            default:
                System.out.println("Average");
        }

        // For loop, continue and labeled break
        int count = 0;

        check:
        for(int i = 0; i < marks.length; i++) {

            if(marks[i] < 0)
                continue;

            if(marks[i] < 50)
                break check;

            System.out.println(marks[i]);
            count++;
        }

        // While loop
        int i = 0;
        while(i < 3) {
            System.out.println("While loop");
            i++;
        }

        // Do-while loop
        int j = 0;
        do {
            System.out.println("Do-while loop");
            j++;
        } while(j < 3);

        System.out.println("Samples count = " + count);
    }
}

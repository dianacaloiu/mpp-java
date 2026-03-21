package eu_deic_3;

public class ProgMainNonOop {
    public static void main(String[] args) {
        // Find out the average mark of the class
        // 2 students, 3 disciplines

        short[][] studentsMarksAtDisciplines = new short[][] {
                {8, 7, 4, 10, 10},
                {2, 2, 10, 10, 10}
        };
        int studentsNo = studentsMarksAtDisciplines.length;
        int lectNo = studentsMarksAtDisciplines[0].length;
        float[] avgStudMark = new float[studentsNo];

        int i = 0;
        while ( i < studentsNo) {
            avgStudMark[i] = 0;
            int j = 0;
            while ( j < lectNo) {
                avgStudMark[i] += studentsMarksAtDisciplines[i][j];
                j++;
            }
            avgStudMark[i] /= lectNo;
            i++;
        }

        for (i = 0; i < studentsNo; i++) {
            System.out.println("The average mark for the student "+ i +" is = "+
                    avgStudMark[i]);
        }

    }
}
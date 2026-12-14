// Nachon inthachan
// 692115012
// tor.loveistor@gmail.com i used AI for the expidition of the code because i have no idea how code work. and may be you seen the code are like AI yes it like because i used AI forthe guide.

import java.io.File;
import java.util.Scanner;
import java.util.Vector;

public class P1 {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java P1 <-n|-f|-l> <csv file>");
            return;
        }

        String option = args[0];
        String fileName = args[1];

        if (!option.equals("-n") && !option.equals("-f") && !option.equals("-l")) {
            System.out.println("Usage: java P1 <-n|-f|-l> <csv file>");
            return;
        }

        Vector<Student> list = new Vector<Student>();

        try {
            Scanner sc = new Scanner(new File(fileName), "UTF-8");

            for (int i = 0; i < 7; i++) {
                if (sc.hasNextLine()) {
                    sc.nextLine();
                }
            }

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.trim().equals("")) {
                    continue;
                }

                String[] data = line.split(",");
                String id = data[1].trim();
                String firstName = data[2].trim();
                String lastName = data[3].trim();

                list.add(new Student(id, firstName, lastName));
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("File not found: " + fileName);
            return;
        }

        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - 1 - i; j++) {
                Student s1 = list.get(j);
                Student s2 = list.get(j + 1);
                boolean swap = false;

                if (option.equals("-n")) {
                    if (s1.getStudentId().compareTo(s2.getStudentId()) > 0) {
                        swap = true;
                    }
                } else if (option.equals("-f")) {
                    if (s1.getFirstName().compareToIgnoreCase(s2.getFirstName()) > 0) {
                        swap = true;
                    }
                } else if (option.equals("-l")) {
                    if (s1.getLastName().compareToIgnoreCase(s2.getLastName()) > 0) {
                        swap = true;
                    }
                }

                if (swap) {
                    list.set(j, s2);
                    list.set(j + 1, s1);
                }
            }
        }

        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            System.out.println(s.getStudentId() + " " + s.getFirstName() + " " + s.getLastName());
        }
    }
}

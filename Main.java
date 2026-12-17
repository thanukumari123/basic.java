import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        train asraexp = new train();
        asraexp.addcomp(20);
        asraexp.addcomp(30);
        asraexp.addcomp(40);
        asraexp.printdata();
        asraexp.deleteend();
        asraexp.printdata();
        asraexp.deletebegin();
        asraexp.printdata();
    }
}

class comp {
    int pass;
    comp link;

    comp(int data) {
        this.pass = data;
        this.link = null;
    }
}

class train {
    comp head = null;
    void addcomp(int data) {
        comp s1 = new comp(data);

        if (head == null) {
            head = s1;
        } else {
            comp nenu = head;

            while (nenu.link != null) {
                nenu = nenu.link;
            }

            nenu.link = s1;
        }
    }
    void printdata() {
        if (head == null) {
            System.out.println("No data");
        } else {
            comp tc = head;

            while (tc != null) {
                System.out.print(tc.pass + "->");
                tc = tc.link;
            }

            System.out.println("bye!");
        }
    }
    void addbegin(int data) {
        comp n1 = new comp(data);

        n1.link = head;
        head = n1;
    }
    void deleteend() {
        if (head == null) {
            System.out.println("No nodes");
        } else if (head.link == null) {
            head = null;
        } else {
            comp tc = head;

            while (tc.link.link != null) {
                tc = tc.link;
            }

            tc.link = null;
        }
    }
    void deletebegin() {
        if (head == null) {
            System.out.println("No nodes");
        } else {
            head = head.link;
        }
    }
}
package passBy;

class Refrence {
    public static void main(String[] args) {
        Point P1 = new Point(4, 5);
        System.out.println(P1);
        move(P1);
        System.out.println(P1);
    }
    public static void move(Point p){
        p.x++;
        p.y++;
        System.out.println(p);
    }

    public static class Point {
        int x;
        int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
   
        @Override
        public String toString() {
           return "Point(X :" + x +" Y :" + y+ ")";
        }
    }
}

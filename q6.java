// GENRICS 
class q6 {
    public static <T extends Comparable<T>> T maximumvalue(T a, T b){
        return (a.compareTo(b)>0)?a:b;
    }
    public static void main(String[] args) {
        System.out.println(maximumvalue(150, 240));
        System.out.println(maximumvalue(71.81, 71.18));
    }
}
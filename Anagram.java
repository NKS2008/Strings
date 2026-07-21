import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        s1 = s1.toLowerCase();
        s1 = s1.replaceAll("[^a-z0-9]", "");
        s2 = s2.toLowerCase();
        s2 = s2.replaceAll("[^a-z0-9]", "");
        char[] a = s1.toCharArray();
        char []b = s2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        System.out.println(s1);
        System.out.println(s2);
        if(Arrays.equals(a,b)){
          System.out.println("y");
        }
        else{
          System.out.println("n");
        }
    }
}
          

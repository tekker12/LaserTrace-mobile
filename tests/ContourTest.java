import de.lasertrace.mobile.Contours;
public class ContourTest {
 static void check(boolean b){if(!b)throw new AssertionError();}
 public static void main(String[] args){
 check(Contours.trace(new boolean[4],2,2).isEmpty());
 String s=Contours.trace(new boolean[]{true},1,1);
 check(s.startsWith("M")&&s.trim().endsWith("Z"));
 s=Contours.trace(new boolean[]{true,true,true,true,false,true,true,true,true},3,3);
 check(s.chars().filter(c->c=='Z').count()==2);
 s=Contours.trace(new boolean[]{true,false,true},3,1);
 check(s.chars().filter(c->c=='Z').count()==2);
 System.out.println("Contour tests passed");
 }
}
package de.lasertrace.mobile;
import java.util.*;
public final class Contours {
 public static String trace(boolean[] mask,int w,int h){
 if(w<=0||h<=0||mask.length!=(long)w*h)throw new IllegalArgumentException();
 int stride=w+1; Map<Integer,ArrayDeque<Integer>> edges=new HashMap<>();
 for(int y=0;y<h;y++)for(int x=0;x<w;x++){int i=y*w+x;if(!mask[i])continue;int a=y*stride+x,b=a+1,c=b+stride,d=a+stride;
 if(y==0||!mask[i-w])add(edges,a,b);
 if(x==w-1||!mask[i+1])add(edges,b,c);
 if(y==h-1||!mask[i+w])add(edges,c,d);
 if(x==0||!mask[i-1])add(edges,d,a);}
 StringBuilder out=new StringBuilder();
 while(!edges.isEmpty()){int start=edges.keySet().iterator().next(),cur=start;ArrayList<Integer> loop=new ArrayList<>();
 do{loop.add(cur);ArrayDeque<Integer> q=edges.get(cur);if(q==null)throw new IllegalStateException("Open contour");int next=q.removeFirst();if(q.isEmpty())edges.remove(cur);cur=next;}while(cur!=start);
 int n=loop.size();if(n<3)continue;boolean first=true;
 for(int i=0;i<n;i++){int a=loop.get((i+n-1)%n),b=loop.get(i),c=loop.get((i+1)%n);if(b-a==c-b)continue;out.append(first?'M':'L').append(b%stride).append(' ').append(b/stride).append(' ');first=false;}if(!first)out.append("Z ");}
 return out.toString();}
 private static void add(Map<Integer,ArrayDeque<Integer>> m,int a,int b){m.computeIfAbsent(a,k->new ArrayDeque<>()).add(b);}
}

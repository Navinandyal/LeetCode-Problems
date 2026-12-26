class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] b=new boolean[101];
        for(int i:bulbs){
            b[i]=!b[i];
        }
        List<Integer> result=new ArrayList<>();
        for(int i=0;i<b.length;i++)
            if(b[i])
                result.add(i);
        return result;


        // List<Integer> b=new ArrayList<>();
        // for(int num:bulbs){
        //     if(b.contains(num))
        //         b.remove(Integer.valueOf(num));
        //     else
        //         b.add(num);
        // }
        // return b;
    }
}
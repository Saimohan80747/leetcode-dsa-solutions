class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> set=new HashSet<>();
        HashSet<String> vis=new HashSet<>();
        for(String s:wordList) set.add(s);
        vis.add(beginWord);
        Queue<Pair<String,Integer>> q=new LinkedList<>();
        q.add(new Pair(beginWord,1));
        while(!q.isEmpty()){
            Pair p=q.poll();
            String s=(String)p.getKey();
            System.out.println(s);
            int lev=(int)p.getValue();
            if(s.equals(endWord)) return lev;
            char[] arr=s.toCharArray();
            for(int i=0;i<arr.length;i++){
                char c=arr[i];
                for(int j=0;j<26;j++){
                    arr[i]=(char)(j+'a');
                    String modi=new String(arr);
                    if(set.contains(modi) && !vis.contains(modi)){
                        q.add(new Pair(modi,lev+1));
                        vis.add(modi);
                    }
                }
                arr[i]=c;
            }
        }
        return 0;
    }
}
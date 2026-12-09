import java.util.*;

class Solution {
    private int count = 0;
    
    public int solution(String[][] relation) {
        bfs(relation);
        return count;
    }
    
    
    private void bfs(String[][] relation){
        String[][] transArray = transArray(relation);
        
        Queue<Set<Integer>> queue = new ArrayDeque<>();
        Set<Set<Integer>> visited = new HashSet<>();
        Set<Set<Integer>> candidateKeys = new HashSet<>();
        
        for(int i=0; i<transArray.length; i++){
            Set<Integer> set = new HashSet<>();
            set.add(i);
            queue.add(set);
            visited.add(set);
        }
        
        while(!queue.isEmpty()){
            Set<Integer> cur = queue.poll();
            
            boolean possible = true;
                
            for(Set<Integer> candidateKey : candidateKeys){
                if(cur.containsAll(candidateKey)){
                    possible = false;
                    break;
                }
            }

            if(!possible) continue;
            
            if(isCandidate(cur, transArray)){
                count++;
                candidateKeys.add(cur);
                continue;
            }
            
            for(int i=0; i < transArray.length; i++){
                Set<Integer> tempSet = new HashSet<>(cur);
                
                if(!tempSet.add(i)) continue;
                
                if(visited.contains(tempSet)) continue;
                
                queue.offer(tempSet);
                visited.add(tempSet);           
                
            }
        } 
    }
    
    private String[][] transArray(String[][] relation){
        String[][] newArray = new String[relation[0].length][relation.length];
        for(int i=0; i < relation.length; i++){
            for(int j=0; j<relation[0].length; j++){
                newArray[j][i] = relation[i][j];
            }
        }
        return newArray;
    }
    
    private boolean isCandidate(Set<Integer> colNum, String[][] transRelation){
        
        String[] concatArray = new String[transRelation[0].length];
        Arrays.fill(concatArray, "");
        
        for(int i : colNum){
            for(int j=0; j<transRelation[0].length; j++){
                concatArray[j] += transRelation[i][j] + "|";
            }
        }
        
        Set<String> set = new HashSet<>();
        
        for(String s : concatArray){
            if(!set.add(s)){
                return false;
            }
        }
        return true;
    }
    
    
}






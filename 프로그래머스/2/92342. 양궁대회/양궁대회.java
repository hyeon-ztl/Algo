class Solution {
    
    int[] arrow ;
    int[] apeach;
    int n ;
    
    int[] answer;
    boolean isWin;
    int maxScore;
    
    public int[] solution(int n, int[] info) {
        isWin = false;
        maxScore = 0;
        answer = new int[11];
        this. n = n;
        apeach = info;
        
        arrow = new int [11];
        
        combine(0, 0);
        
        int[] dummy = new int[1];
        dummy[0] = -1;
        if(isWin == false) return dummy;
        
        return answer;
        
        
    }
    
    // 중복조합
    void combine (int idx, int sidx) {
        //기저조건
        if(sidx == n){// 다쏨
            test();
            return;
        }
        if(idx > 10) return;
        
        //재귀부분 - 스스로를 선택하거나 다음걸로 넘기거나
        combine(idx+1, sidx); //다음걸로 넘김
        
        arrow[idx] ++; 
        combine(idx, sidx+1); //스스로를 선택
        arrow[idx] --;
        
    }
    
    void test () {
        int lionScore = 0;
        int apeachScore = 0;
        
        // 점수 계산
        for(int i=0; i<11; i++){
            
            if(arrow[i] > apeach[i]) lionScore += 10-i;
            else if(arrow[i] + apeach[i] == 0) continue;
            else apeachScore += 10 -i;
        }
        
        if(lionScore > apeachScore){
            isWin = true;
            if(lionScore - apeachScore > maxScore){
                maxScore = lionScore - apeachScore;
                changeAnswer();
            }
            else if(lionScore - apeachScore == maxScore){
                
                int k = 10;
                while(k>=0){
                    if(arrow[k] < answer[k]) break;
                    if(arrow[k] > answer[k]){
                        changeAnswer();
                        break;
                    }
                    k--;
                }
                
            }// end of elif
        }
        // else{
        // // System.out.println(arrow);
        // // // System.out.println("lion: "+lionScore+"/ apeach"+apeachScore);
        // }

        
    }// end of test
    
    void changeAnswer(){
        for(int i=0; i<11; i++){
            answer[i] = arrow[i];
        }
    }// end of change
}

/*
1. 그리디 아님
2. 완탐? 
-> 10 Cn 
-> 중복조합으로?
아냐 비효율적

10개를 꽂앗어 .. 

dp 도아닌듯한데 


이분탐색으로 가능할듯함
ㄹ


*/

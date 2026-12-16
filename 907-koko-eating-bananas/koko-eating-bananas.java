class Solution {
    public boolean canEat(int[] piles,int kele,int ghante){
        int[] answer=new int[piles.length];
        for(int i=0;i<piles.length;i++){
            answer[i]=(piles[i] + kele - 1) / kele;
        }
        long sum=0;
        for(int i=0;i<answer.length;i++){
            sum+=(long) answer[i];
        }
        return sum<=ghante;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int maxi=piles[0];
        for(int pile:piles){
            maxi=Math.max(maxi,pile);
        }
        int minKelas=1;
        int maxKelas=maxi;
        int minimumKele=0;
        while(minKelas<=maxKelas){
            int kele=minKelas+(maxKelas-minKelas)/2;
            if(canEat(piles,kele,h)){
                minimumKele=kele;
                maxKelas=kele-1;
            }else{
                minKelas=kele+1;
            }
               
            
        }
        return minimumKele;
    }
}
class Solution {
    public int minNumberOfHours(int initialEnergy, int initialExperience, int[] energy, int[] experience) {
        int training=0,totalEnergy=0;
        for(int e:energy) totalEnergy+=e;
        if(initialEnergy<=totalEnergy) training+=totalEnergy+1-initialEnergy;
        for(int i=0;i<energy.length;i++){
            if(initialExperience<=experience[i]){
                int needed=experience[i]+1-initialExperience;
                training+=needed;
                initialExperience+=needed;
            }
            initialEnergy-=energy[i];
            initialExperience+=experience[i];
        }
        return training;
    }
}
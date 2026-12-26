class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> onBulbs = new ArrayList<>();
        for(int i = 0; i < bulbs.size(); i++){
            int currentBulb = bulbs.get(i);
            if(!onBulbs.contains(currentBulb)){       // if the bulb is not on, we will add it in onBulbs
                onBulbs.add(currentBulb);
            }
            else{
                int index = onBulbs.indexOf(currentBulb);     //if it on then we will get its index and the remove the bulb
                onBulbs.remove(index);
            }
        }
        Collections.sort(onBulbs);
        return onBulbs;
    }
}


// we can have anothe approach
// in this approach at the end of all operations, the bulbs that are present in even numbers 
//will get turned off and the odd numbered bulbs will get left on so we will add it to onBulbs
// class Solution {
//     public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
//         HashMap<Integer,Integer> freqBulb = new HashMap<>();
//         List<Integer> onBulbs = new ArrayList<>();
//         for(int i = 0; i < bulbs.size(); i++){
//             freqBulb.put(bulbs.get(i),freqBulb.getOrDefault(bulbs.get(i),0) + 1);
//         }
//         for(int i = 0; i < bulbs.size(); i++){
//             if(freqBulb.get(bulbs.get(i)) % 2 != 0){
//                 onBulbs.add(bulbs.get(i));
//             }
//         }
//         Collections.sort(onBulbs);
//         return onBulbs;
//     }
// }
// this solution has a small bug in [1,1,1] testcase
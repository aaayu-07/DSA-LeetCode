class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] arr = new boolean[101];

        for(int i = 0; i < bulbs.size(); i++){
            if(arr[bulbs.get(i)] == true){
                arr[bulbs.get(i)] = false;
            }
            else  arr[bulbs.get(i)] = true;
        }

         List<Integer> list = new ArrayList<>();

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == true){
               list.add(i);
            }
        }

        return list;
    }
}
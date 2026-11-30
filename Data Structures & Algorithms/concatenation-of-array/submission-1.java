class Solution {
    public int[] getConcatenation(int[] numbers) {
        int[] newArray = new int[numbers.length*2];
        for(int i = 0; i<numbers.length; i++){
            newArray[i] += numbers[i];
            newArray[i+numbers.length] = numbers[i];
        }
        return newArray;
        
    }
}
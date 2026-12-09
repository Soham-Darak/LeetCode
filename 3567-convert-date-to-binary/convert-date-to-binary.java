class Solution {
    public String convertDateToBinary(String date) {
        // 1. Extract the full substrings (end index is exclusive)
        String yearStr = date.substring(0, 4);
        String monthStr = date.substring(5, 7);
        String dayStr = date.substring(8, 10);

        // 2. Convert each substring to an integer, then to a binary string
        String yearBin = Integer.toBinaryString(Integer.parseInt(yearStr));
        String monthBin = Integer.toBinaryString(Integer.parseInt(monthStr));
        String dayBin = Integer.toBinaryString(Integer.parseInt(dayStr));

        // 3. Join them with hyphens and return
        return yearBin + "-" + monthBin + "-" + dayBin;
    }
}

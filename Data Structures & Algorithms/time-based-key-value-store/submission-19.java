class TimeMap {
    HashMap<String, List<String[]>> map;
    
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key)) {
            map.put(key, new ArrayList<String[]>());
        }
        List<String[]> tmp = map.get(key);
        tmp.add(new String[]{String.valueOf(timestamp), value});
        map.put(key, tmp);
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)) {
            return "";
        }

        List<String[]> tmp = map.get(key);
        int start = 0;
        int end = tmp.size()-1;
        String result = "";

        while(start <= end) {
            int mid = (start + end) / 2;

            if(Integer.parseInt(tmp.get(mid)[0]) <= timestamp) {
                result = tmp.get(mid)[1];
                start = mid+1;
            } else {
                end = mid - 1;
            }
        }
        return result;
    }
}
class TimeMap {
    HashMap<String, List<Object[]>> time;
    public TimeMap() {
        time = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!time.containsKey(key)){
            time.put(key, new ArrayList<>());
        }
        time.get(key).add(new Object[]{timestamp, value});
    }
    
    public String get(String key, int timestamp) {
        if(!time.containsKey(key)){
            return "";
        }
        List<Object[]> list = time.get(key);
        int l = 0, r = list.size() - 1;
        String res = "";
        while(l<=r){
            int mid = l+(r-l)/2;
            int midTime = (int)list.get(mid)[0];
            if(midTime <= timestamp){
                res = (String)list.get(mid)[1];
                l = mid + 1;
            }else{
                r = mid - 1;
            }
        }
        return res;
    }
}

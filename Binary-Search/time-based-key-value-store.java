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

        for(int i=list.size() - 1;i>=0;i--){
            if((int)list.get(i)[0] <= timestamp){
                return (String)list.get(i)[1];
            }
        }
        return "";
    }
}

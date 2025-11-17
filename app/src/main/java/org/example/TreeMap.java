package org.example;

public class TreeMap {
    public SplayTree newMap;
    public TreeMap(){
        newMap = new SplayTree();
    }
    public void insert(String key, String value){
        newMap.insert(key, value);
    }
    public String get(String key){
        return (newMap.search(key));
    }
    public void delete(String key){
        newMap.delete(key);
    }
}

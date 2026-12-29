class LRUCache {
    unordered_map<int,int> keytovalue;
    unordered_map<int,list<int>::iterator> keytoNode;
    list<int> orderofkeys;
    int cap;
    void remove(){
        int removedkey = orderofkeys.front();
        orderofkeys.pop_front();
        keytovalue.erase(removedkey);
        keytoNode.erase(removedkey);
    }
    void updatetonow(int key){
        if(keytoNode.count(key)){
            auto it = keytoNode[key];
            orderofkeys.erase(it);
        }
        orderofkeys.push_back(key);
        keytoNode[key] = --orderofkeys.end();
    }
public:
    LRUCache(int capacity) {
        cap = capacity;
    }
    
    int get(int key) {
        if(!keytovalue.count(key)){
            return -1;
        }
        updatetonow(key);
        return keytovalue[key];

    }
    
    void put(int key, int value) {
        keytovalue[key] = value;
        updatetonow(key);

        if(keytovalue.size()>cap){
            remove();
        }
    }
};

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache* obj = new LRUCache(capacity);
 * int param_1 = obj->get(key);
 * obj->put(key,value);
 */
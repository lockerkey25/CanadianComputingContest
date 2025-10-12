#include <bits/stdc++.h>
using namespace std;

int main() {
    ios::sync_with_stdio(0), cin.tie(0), cout.tie(0);
        int X, Y, G;
    cin >> X;
    vector<pair<string,string>> together(X);
    for (int i = 0; i < X; i++) cin >> together[i].first >> together[i].second;
    cin >> Y;
    vector<pair<string,string>> separate(Y);
    for (int i = 0; i < Y; i++) cin >> separate[i].first >> separate[i].second;
    cin >> G;
    unordered_map<string,int> groupMap;
    
    for (int i = 0; i < G; i++) {
        string a,b,c;
        cin >> a >> b >> c;
        groupMap[a] = groupMap[b] = groupMap[c] = i;
    }
    int violations = 0;
    for (auto p :together) if (groupMap[p.first] != groupMap[p.second]) violations++;
    for (auto p :separate) if (groupMap[p.first] == groupMap[p.second]) violations++;
    cout << violations;
}

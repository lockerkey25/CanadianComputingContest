#include <bits/stdc++.h>
using namespace std;
using ll = long long;

int main() {
    ios::sync_with_stdio(0); cin.tie(0);

    int N;
    cin >> N;
    vector<ll> circle(N);

    int x = 0, i = 0;
    while (cin >> x) {
        circle[i++] = x;
    }
    
    int half = N / 2;
    ll ans = 0;
    for (int i = 0; i < half; i++) {
        if (circle[i] == circle[i + half]) ans += 2;
    }

    cout << ans;
    return 0;
}

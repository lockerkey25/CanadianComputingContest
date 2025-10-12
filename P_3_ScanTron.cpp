#include <bits/stdc++.h>
using namespace std;
typedef long long ll;

int main() {
    ios::sync_with_stdio(0), cin.tie(0), cout.tie(0);
    int N;
    cin >> N;

    string william;
    string answer;
    cin >> william >> answer;

    vector<int> suffix(N+1, 0);
    for (int i = N-1; i >= 1; i--) {
        suffix[i] = suffix[i+1] + (william[i] == answer[i-1]);
    }

    int maxScore = 0;
    int prefixScore = 0;

    for (int i = 0; i < N; i++) {
        if (i > 0 && william[i-1] == answer[i-1]) {
            prefixScore++;
        }
        int score = prefixScore + suffix[i+1];
        maxScore = max(maxScore, score);
    }

    cout << maxScore;
    return 0;
}
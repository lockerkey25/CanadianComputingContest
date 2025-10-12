#include <bits/stdc++.h>
using namespace std;

int main() {
    ios::sync_with_stdio(0), cin.tie(0), cout.tie(0);

    int N;
    cin >> N;

    vector<pair<int, int>> obs(N);
    for (int i = 0; i < N; i++) cin >> obs[i].first >> obs[i].second;

    double maxSpeed = 0.0;

    for (int i = 0; i < N; i++) {
        for (int j = i + 1; j < N; j++) {
            int t1 = obs[i].first, x1 = obs[i].second;
            int t2 = obs[j].first, x2 = obs[j].second;

            double speed = abs(x2 - x1) / (double)abs(t2 - t1);
            maxSpeed = max(maxSpeed, speed);
        }
    }

    cout << fixed << setprecision(6) << maxSpeed;
}

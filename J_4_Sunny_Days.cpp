#include <bits/stdc++.h>
using namespace std;
typedef long long ll;

int main() {
    ios::sync_with_stdio(0), cin.tie(0), cout.tie(0);

    int N;
    cin >> N;
    vector<bool> sun(N);

    for (int i = 0; i < N; i++) {
        char c;
        cin >> c;
        sun[i] = (c == 'S');
    }

    int left = 0, count = 0, maxLen = 0;
    for (int right = 0; right < N; right++) {
        if (!sun[right]) count++;

        while (count > 1) {
            if (!sun[left]) count--;
            left++;
        }
        maxLen = max(maxLen, right - left + 1);
    }

    if (count == 0) {
        cout << N - 1 << "\n";
    } else {
        cout << maxLen << "\n";
    }

    return 0;
}

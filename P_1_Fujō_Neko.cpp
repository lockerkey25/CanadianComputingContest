#include <bits/stdc++.h>
using namespace std;

int main() {
    ios::sync_with_stdio(0), cin.tie(0);

    int R, C;
    cin >> R >> C;

    vector<string> grid(R);
    for (int i = 0; i < R; i++) cin >> grid[i];

    int Q;
    cin >> Q;

    while (Q--) {
        int x, y;
        cin >> x >> y;
        x--; y--;

        bool canSee = 0;

        for (int j = x; j >= 0; j--) {
            if (grid[y][j] == 'X') {
                canSee = true;
                break;
            }
        }
        for (int j = x; !canSee && j < C; j++) {
            if (grid[y][j] == 'X') {
                canSee = true;
                break;
            }
        }
        for (int i = y; !canSee && i >= 0; i--) {
            if (grid[i][x] == 'X') {
                canSee = true;
                break;
            }
        }
        for (int i = y; !canSee && i < R; i++) {
            if (grid[i][x] == 'X') {
                canSee = true;
                break;
            }
        }

        cout << (canSee ? 'Y' : 'N') << '\n';
    }

    return 0;
}

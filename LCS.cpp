#include <iostream>
#include<vector>
#include<string>

using namespace std;

struct cell {
	int value;
	char dir;
};

vector<vector<struct cell>> LCS (string a,string b) {
	int m = a.length(), n=b.length();
	vector<vector<struct cell>> cost(m+1,vector<struct cell>(n+1));

	for(int i=0; i<=m; i++) {
		for(int j=0; j<=n; j++) {
			if(i==0 || j==0) {
				cost[i][j].value=0;
				cost[i][j].dir = 'h';
			} else if(a[i-1] == b[j-1] ) {
				cost[i][j].value = cost[i-1][j-1].value+1;
				cost[i][j].dir = 'd';
			} else if(cost[i-1][j].value >= cost[i][j-1].value) {
				cost[i][j].value = cost[i-1][j].value;
				cost[i][j].dir = 'u';
			} else {
				cost[i][j].value = cost[i][j-1].value;
				cost[i][j].dir = 's';
			}
		}
	}

	return cost;
}

void printLCS(string a,int i,int j,vector<vector<struct cell>> cost) {
	if(i==0 || j==0)
		return;

	if(cost[i][j].dir == 'd') {
		printLCS(a,i-1,j-1,cost);
		cout << a[i-1];
	} else if(cost[i][j].dir == 'u')
		printLCS(a,i-1,j,cost);
	else
		printLCS(a,i,j-1,cost);
}
int main() {
	string X = "AGCCCTAAGGGCTACCTAGCTT";
	string Y = "GACAGCCTACAAGCGTTAGCTTG";

	vector<vector<struct cell>> cost = LCS(X,Y);
	cout << "Matrix:\n";
	for (int i = 0; i <= X.length(); i++) {
		for (int j = 0; j <= Y.length(); j++) {
			cout << cost[i][j].value << "/" << cost[i][j].dir << " ";
		}
		cout << "\n";
	}
	cout << "The longest common sequence : ";
	printLCS(X,X.length(),Y.length(),cost);
	cout << endl;
	cout << "\nThe length of longest common subsequence : " << cost[X.length()][Y.length()].value << endl;

}
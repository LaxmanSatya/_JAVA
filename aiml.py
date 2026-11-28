from scipy.stats import bayes_mvs

# Simple Bayes calculation
P_A = 0.2
P_B_given_A = 0.8
P_B_given_not_A = 0.1

P_B = (
    P_B_given_A * P_A
    + P_B_given_not_A * (1 - P_A)
)

P_A_given_B = (P_B_given_A * P_A) / P_B

print(P_A_given_B)


----------------------------------------------

import networkx as nx

G = nx.Graph()

G.add_weighted_edges_from([
    ('A', 'B', 2),
    ('A', 'C', 4),
    ('B', 'D', 3),
    ('C', 'D', 1)
])

path = nx.astar_path(
    G, 'A', 'D',
    heuristic=lambda u, v: 0,
    weight='weight'
)

print(path)


-----------------------------------------------

import networkx as nx

G = nx.Graph()
G.add_edges_from([
    ('A', 'B'),
    ('A', 'C'),
    ('B', 'D')
])

print(list(nx.bfs_tree(G, 'A')))

---------

import networkx as nx

G = nx.Graph()
G.add_edges_from([
    ('A', 'B'),
    ('A', 'C'),
    ('B', 'D')
])

print(list(nx.dfs_tree(G, 'A')))


def solve_n_queens(n):
    board = [-1] * n

    def is_safe(r, c):
        for prev_r in range(r):
            if board[prev_r] == c or abs(board[prev_r] - c) == abs(prev_r - r):
                return False
        return True

    def solve(r):
        if r == n:
            for row in board:
                print(" ".join("Q" if col == row else "." for col in range(n)))
            print()
            return

        for c in range(n):
            if is_safe(r, c):
                board[r] = c
                solve(r + 1)

    solve(0)

solve_n_queens(4)
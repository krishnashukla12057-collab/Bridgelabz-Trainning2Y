def solve_n_queens(n, find_all=True, forbidden=None):
    if forbidden is None:
        forbidden = set()

    board = [-1] * n
    used_cols = [False] * n
    diag1 = [False] * (2 * n - 1)  # row - col + n - 1
    diag2 = [False] * (2 * n - 1)  # row + col
    solutions = []

    def backtrack(row):
        if row == n:
            solutions.append(board.copy())
            return not find_all

        for col in range(n):
            d1 = row - col + n - 1
            d2 = row + col

            if (row, col) in forbidden:
                continue
            if used_cols[col] or diag1[d1] or diag2[d2]:
                continue

            board[row] = col
            used_cols[col] = True
            diag1[d1] = True
            diag2[d2] = True

            stop = backtrack(row + 1)

            board[row] = -1
            used_cols[col] = False
            diag1[d1] = False
            diag2[d2] = False

            if stop:
                return True

        return False

    backtrack(0)
    return solutions

# Find all solutions for N = 4
solutions = solve_n_queens(4)
print("Number of solutions:", len(solutions))
for solution in solutions:
    for col in solution:
        print(" ".join("Q" if c == col else "." for c in range(4)))
    print()

# Find only the first solution:
# print(solve_n_queens(8, find_all=False))

# Example with forbidden squares:
# print(solve_n_queens(4, forbidden={(0, 0), (2, 1)}))

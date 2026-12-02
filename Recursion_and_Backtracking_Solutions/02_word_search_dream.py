grid = [
    ["C", "A", "T", "S"],
    ["O", "R", "E", "A"],
    ["D", "E", "A", "M"],
    ["E", "L", "L", "S"]
]

word = "DREAM"
rows = len(grid)
cols = len(grid[0])

def search(r, c, index, visited, path):
    if index == len(word):
        return path

    if (r < 0 or r >= rows or c < 0 or c >= cols):
        return None
    if (r, c) in visited or grid[r][c] != word[index]:
        return None

    visited.add((r, c))
    path.append((r, c))

    for dr in [-1, 0, 1]:
        for dc in [-1, 0, 1]:
            if dr == 0 and dc == 0:
                continue
            result = search(r + dr, c + dc, index + 1, visited, path)
            if result is not None:
                return result

    visited.remove((r, c))
    path.pop()
    return None

found_path = None
for r in range(rows):
    for c in range(cols):
        if grid[r][c] == word[0]:
            found_path = search(r, c, 0, set(), [])

print("Word found:", found_path is not None)
print("Path (row, column):", found_path)

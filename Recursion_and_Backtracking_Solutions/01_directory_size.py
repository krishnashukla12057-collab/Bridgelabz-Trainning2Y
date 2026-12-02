from pathlib import Path

def directory_size(path):
    path = Path(path)

    if path.is_file():
        return path.stat().st_size

    total = 0
    for item in path.iterdir():
        if item.is_file():
            total += item.stat().st_size
        elif item.is_dir():
            total += directory_size(item)

    return total

# Example:
# print(directory_size("project"))

from pathlib import Path
import shutil

#dictionary: file categories
FILE_CATEGORIES = {
    "images": [".png", "jpg", ".jpeg", ".gif"],
    "documents": [".pdf", ".doc", ".docx", ".txt"],
    "audio": [".mp3"],
    "video": [".mp4", ".mov"],
    "archives": [".zip", ".rar", ".7z"],
    "code": ["py", ".cpp", ".java", ".css", ".html"],
}

#Returns the name of a category based on the file extension.
def get_category(file_extension: str) -> str:
    for category, extensions in FILE_CATEGORIES.items():
        if file_extension.lower() in extensions:
            return category
    return "other"

def organize_folder(folder_path: str) -> None:
    folder = Path(folder_path)

    #does the folder exist?
    if not folder.exists():
        print("Error: The folder does not exist")
        return
    
    if not folder.is_dir():
        print("Error: The path is not a folder.")
        return
    
    #Iterate through the items in a folder
    for item in folder.iterdir():
        if item.is_dir():
            continue

        extension = item.suffix

        category = get_category(extension)

        destination_folder = folder / category
        destination_folder.mkdir(exist_ok=True)

        # Destination path for the file
        destination_file = destination_folder / item.name

        counter = 1
        while destination_file.exists():
            destination_file = destination_folder / f"{item.stem}_{counter}{item.suffix}"
            counter += 1

        shutil.move(str(item), str(destination_file))
        print(f"moved: {item.name} -> {category}/")

def main():
    print("File Organizer")
    folder_path = input("Enter the path to the folder you want to organize: ")
    organize_folder(folder_path)

if __name__ == "__main__":
    main()
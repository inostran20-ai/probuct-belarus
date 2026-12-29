from pathlib import Path
from zipfile import ZIP_DEFLATED, ZipFile

ROOT = Path(__file__).resolve().parent
OUTPUT = ROOT.parent / "VideoInterestFinder.elyx"
FILES = (
    "refmap.yml",
    "metainfo.yml",
    "main.py",
    "storage.py",
    "interest.py",
    "telegram.py",
)


def main() -> None:
    with ZipFile(OUTPUT, "w", ZIP_DEFLATED) as archive:
        for name in FILES:
            archive.write(ROOT / name, name)
    print(OUTPUT)


if __name__ == "__main__":
    main()

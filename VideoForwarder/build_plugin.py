from pathlib import Path
from zipfile import ZIP_DEFLATED, ZipFile

ROOT = Path(__file__).resolve().parent
OUTPUT = ROOT.parent / "VideoForwarder.elyx"
PLUGIN_OUTPUT = ROOT.parent / "video_forwarder.plugin"
FILES = (
    "refmap.yml",
    "metainfo.yml",
    "main.py",
)


def main() -> None:
    with ZipFile(OUTPUT, "w", ZIP_DEFLATED) as archive:
        for name in FILES:
            archive.write(ROOT / name, name)
    PLUGIN_OUTPUT.write_bytes((ROOT / "main.py").read_bytes())
    print(OUTPUT)
    print(PLUGIN_OUTPUT)


if __name__ == "__main__":
    main()

void main() throws IOException {
    Path source = Path.of("f.txt");
    Path comp = Path.of("c.txt");
    Path decomp = Path.of("d.txt");
    compress(source, comp);
    decompress(comp, decomp);
}

void compress(Path input, Path output) throws IOException {
    List<String> lines = Files.readAllLines(input);
    List<String> compressed = new ArrayList<>();

    int count = 1;
    for (int i = 0; i < lines.size(); i++) {
        String current = lines.get(i);

        if (i + 1 < lines.size() && current.equals(lines.get(i + 1))) {
            count++;
        } else {
            if (count > 1) {
                compressed.add(current + "\\g" + count);
            } else {
                compressed.add(current);
            }
            count = 1;
        }
    }

    Files.write(output, compressed);
}

void decompress(Path compressedPath, Path restoredPath) throws IOException {
    List<String> lines = Files.readAllLines(compressedPath);
    List<String> restored = new ArrayList<>();
    String marker = "\\g";

    for (String line : lines) {
        int markerIndex = line.lastIndexOf(marker);

        if (markerIndex != -1 && markerIndex + marker.length() < line.length()) {
            String originalText = line.substring(0, markerIndex);
            String countPart = line.substring(markerIndex + marker.length());

            try {
                int count = Integer.parseInt(countPart);
                for (int i = 0; i < count; i++) {
                    restored.add(originalText);
                }
                continue;
            } catch (NumberFormatException ignored) {}
        }
        restored.add(line);
    }

    Files.write(restoredPath, restored);
}

public int countWords(List<String> words, char c, char d, int len) {
    int count = 0;

    for (String word : words) {
        if (word.length() == len &&
                word.indexOf(c) != -1 &&
                word.indexOf(d) == -1) {

            count++;
        }
    }

    return count;
}

void main() {
}
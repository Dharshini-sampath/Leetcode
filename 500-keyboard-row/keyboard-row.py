
       
class Solution:
    def findWords(self, words):

        row1 = "qwertyuiop"
        row2 = "asdfghjkl"
        row3 = "zxcvbnm"

        result = []

        for word in words:
            w = word.lower()

            if all(ch in row1 for ch in w):
                result.append(word)

            elif all(ch in row2 for ch in w):
                result.append(word)

            elif all(ch in row3 for ch in w):
                result.append(word)

        return result

       
       

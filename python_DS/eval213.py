# `letters = "abcdefghijklmnopqrstuvwxyz"` 를 두고 각 글자의 `letters.index(c) + 1` 누적.
words = input().split()

# a~z까지 각 글자
letters = "abcdefghijklmnopqrstuvwxyz"

# 입력받은 단어들을 순회하며 각각 구함
for char in words:

    # 인덱스 값 총합 변수
    total = 0

    # 구한 단어를 각 스펠링으로 분해하여 letters의 인덱스 값 위치 구함
    for c in char:
        total += letters.index(c) + 1  # 총합 변수에 저장

    # 결과 출력
    print(f"{char}: {total}")
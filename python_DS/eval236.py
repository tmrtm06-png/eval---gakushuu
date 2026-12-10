# 정수를 `str()` 로 변환 후 각 글자를 `int()` 로 다시 변환해 누적 합/곱.
n = int(input())

# 0. 입력받은 n을 문자열로 변경, 그 길이만큼 반복하며 순회
int_to_str = str(n)

# 1. 숫자의 합과 곱을 구하기 위한 변수 선언
digit_total = 0
digit_mult = 1

for i in int_to_str:
    str_to_int = int(i)

    # 2. 자릿수의 값을 각 변수에 가산
    digit_total += str_to_int
    digit_mult *= str_to_int

# 3. 결과 출력
print(f"합: {digit_total}")
print(f"곱: {digit_mult}")

# 피드백
# 중간 변수 없이 문자열을 int()로 바로 변환하여 계산 가능
# digit_total += int(i)
# digit_mult *= int(i)
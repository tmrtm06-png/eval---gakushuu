# 첫 두 항으로 공차 계산 → 나머지가 모두 공차와 일치하는지 검사. 일치하면 마지막 항부터 공차씩 더해 N번 추가.
nums = [int(x) for x in input().split()]
n_next = int(input())

# 0. 첫 두 항으로 공차 계산
# - 등차수열 판별 플래그 변수 작성
diff = nums[1] - nums[0]
arithmetic = True

# 1. 입력받은 숫자들의 나머지가 공차와 일치하는지 검사
for i in range(1, len(nums)):

    # 1-1. 등차가 아닌 경우 플래그 변수 갱신, break
    if nums[i] - nums[i - 1] != diff:
        arithmetic = False
        break

# 2-1. 등차수열인 경우 공백 구분하여 숫자를 출력
# - 등차수열이 아닌 경우 "등차수열 아님" 출력
if arithmetic:
    result = []
    current = nums[-1]
    for _ in range(n_next):
        current += diff
        result.append(str(current)) # 문자열로 변경 필요
    print(" ".join(result))
else:
    print("등차수열 아님")

# 피드백
# 리스트 컴프리헨션을 사용하여 결과를 한 줄로 작성 가능
# 다음 N항 생성 (인덱스 1~n_next 범위)
# result = [str(nums[-1] + diff * i) for i in range(1, n_next + 1)]
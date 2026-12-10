# 현재 증가 구간 list 와 최고 기록 list 두 개를 추적. 증가가 끊기면 cur 초기화하면서 best 갱신.
parts = input().split()
nums = [int(x) for x in parts]

# 현재 증가 구간 리스트를 작성
current_list = [nums[0]] if nums else []

# 최고 기록 리스트를 작성
best_list = []

# 입력받은 parts를 순회하며 인덱스를 참조
for i in range(len(nums) - 1):
    
    # 인덱스를 참조하여 nums가 증가한 경우 현재 리스트에 붙여넣음
    if nums[i] < nums[i + 1]:
        current_list.append(nums[i + 1])
    
    # 증가가 끊김
    else:
        # 현재 리스트의 길이가 최고 기록 리스트보다 큰 경우 
        if len(current_list) > len(best_list):
            best_list = current_list  # 최고 기록 리스트를 갱신
        
        current_list = [nums[i + 1]]  # 현재 리스트를 초기화 후 다음 값을 집어넣는다

# 마지막 값을 반영
if len(current_list) > len(best_list):
    best_list = current_list

# 최고 기록 리스트의 길이
# 구간을 공백 구분하여 한 줄로 출력
print(f"길이: {len(best_list)}")
print(f"구간: {' '.join(map(str, best_list))}")

# 피드백
# best_list를 갱신할 때, current_list를 복사하여 갱신하는 것이 안전함
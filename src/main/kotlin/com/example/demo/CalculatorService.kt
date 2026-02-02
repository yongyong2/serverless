package com.example.demo

import org.springframework.stereotype.Service

@Service
class CalculatorService {

    /**
     * 숫자 리스트의 평균을 계산합니다.
     * 테스트용 - Bugbot 검증을 위한 의도적 버그 포함
     */
    fun calculateAverage(numbers: List<Int>): Double {
        if (numbers.isEmpty()) return 0.0

        var sum = 0
        // 버그 1: off-by-one - 0..numbers.size는 마지막 인덱스 초과로 IndexOutOfBoundsException 발생
        for (i in 0..numbers.size) {
            sum += numbers[i]
        }
        // 버그 2: divisor를 numbers.size 대신 sum으로 잘못 사용 → 항상 1.0 반환
        return sum.toDouble() / sum
    }

    /**
     * 두 수의 비율을 계산합니다.
     * 버그 3: denominator가 0일 때 DivisionByZero (Kotlin에서는 Infinity 반환하지만 의도치 않은 동작)
     */
    fun calculateRatio(numerator: Int, denominator: Int): Double {
        return numerator.toDouble() / denominator
    }

    /**
     * 리스트에서 최대값을 찾습니다.
     * 버그 4: 빈 리스트일 때 get(0) 호출로 IndexOutOfBoundsException
     */
    fun findMax(values: List<Int>): Int {
        var max = values[0]  // values가 비어있으면 크래시
        for (i in 1 until values.size) {
            if (values[i] > max) {
                max = values[i]
            }
        }
        return max
    }
}

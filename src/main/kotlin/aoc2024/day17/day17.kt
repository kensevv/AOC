package aoc2024.day17

import common.*
import kotlin.math.pow

fun main() {
// part 1 example
    val exampleRegisterA = 729L
//    val exampleRegisterB = 0L
//    val exampleRegisterC = 0L
//    val exampleProgram = listOf<Long>(0, 1, 5, 4, 3, 0)

//    part 2 example
//    val exampleRegisterA = 2024L
//    val exampleRegisterB = 0L
//    val exampleRegisterC = 0L
    val exampleProgram = listOf<Long>(0, 3, 5, 4, 3, 0)
//
//    var testAReg = 0L
//    var exRes = runProgram(testAReg, 0, 0, exampleProgram)
//    while (exRes != exampleProgram) {
//        testAReg++
//        exRes = runProgram(testAReg, 0, 0, exampleProgram)
//        if (exampleProgram.takeLast(exRes.size) == exRes) {
//            testAReg *= 8
//            exRes = runProgram(testAReg, 0, 0, exampleProgram)
//        }
//    }

//    println(testAReg)

    val inputRegisterA = 56256477L
    val inputRegisterB = 0L
    val inputRegisterC = 0L
    val inputProgram = listOf<Long>(2, 4, 1, 1, 7, 5, 1, 5, 0, 3, 4, 3, 5, 5, 3, 0)

//    var testAReg = 0L
//    var exRes = runProgram(testAReg, 0, 0, inputProgram)
//    while (exRes != inputProgram) {
//        testAReg++
//        exRes = runProgram(testAReg, 0, 0, inputProgram)
//        if (inputProgram.takeLast(exRes.size) == exRes) {
//            testAReg *= 8
//            exRes = runProgram(testAReg, 0, 0, inputProgram)
//        }
//    }
//
//    println(testAReg)
//    println(exRes)
//    println(runProgram(164542125272765L, inputRegisterB, inputRegisterC, inputProgram))

//    var toPowerOf = exampleProgram.size - 1 // starting from 8^15 to have 16 digits in the output result
//    var testAReg = 8.toDouble().pow(toPowerOf).toLong()
//    var exRes = runProgram(testAReg, 0, 0, exampleProgram)
//
//    for (i in exampleProgram.indices) {
//
//        while (exampleProgram.takeLast(exampleProgram.size - toPowerOf) != exRes.takeLast(exampleProgram.size - toPowerOf)) {
//            testAReg += (8.toDouble().pow(toPowerOf - (i + 1)).toLong())
//        }
//
//        toPowerOf = maxOf(0, toPowerOf - 1)
//    }
//
//    println(testAReg)


//
//    File("somefile3.txt").bufferedWriter().use { out ->
//        while (true) {
//            out.write("$testAReg  ->  ")
//            out.write(exRes.joinToString(","))
//            out.write("\n")
//            testAReg = testAReg + 8.toDouble().pow(n).toLong()
//            n--
//            exRes = runProgram(testAReg, inputRegisterB, inputRegisterC, inputProgram)
//            if(n == 0) break
//        }
//    }

    var initA = 8.0.pow(inputProgram.size - 1).toLong()
    var testRunResult: List<Long> = runProgram(initA, 0, 0, inputProgram)
    var incrementByPower = inputProgram.size - 2
    while (testRunResult != inputProgram) {
        initA += 8.0.pow(incrementByPower).toLong()
        testRunResult = runProgram(initA, 0, 0, inputProgram).toList()

        val matchedCount = inputProgram.size - (incrementByPower + 2)
        if (testRunResult.takeLast(matchedCount) == inputProgram.takeLast(matchedCount)) {
            incrementByPower = (incrementByPower - 1).takeIf { it >= 0 } ?: 0
        }
    }
    val test = initA
    println(test)
}

private fun runProgram(initialA: Long, initialB: Long, initialC: Long, program: List<Long>): MutableList<Long> {
    var regA = initialA
    var regB = initialB
    var regC = initialC

    var instructionPointer = 0L
    val output = mutableListOf<Long>()

    while (instructionPointer < program.size) {
//        println("step: $instructionPointer  ->  a: $regA b: $regB c: $regC out: $output")
        val opcode = program[instructionPointer.toInt()]
        val operand = program[(instructionPointer + 1).toInt()]

        when (opcode) {
            0L -> {
                regA = adv(operand, regA, regB, regC)
//                println("Pointer: $instructionPointer, opcode: $opcode, operand: $operand, regA = $regA || adv")
            }

            1L -> {
                regB = bxl(operand, regB)
//                println("Pointer: $instructionPointer, opcode: $opcode, operand: $operand, regB = $regB || bxl")
            }

            2L -> {
                regB = bst(operand, regA, regB, regC)
//                println("Pointer: $instructionPointer, opcode: $opcode, operand: $operand, regB = $regB || bst")
            }

            3L -> {
//                print("Pointer: $instructionPointer, opcode: $opcode, operand: $operand, if regA ($regA) != 0 -> ")
                if (regA != 0L) { // jnz
//                    print(" pointer = $operand")
                    instructionPointer = operand
                    continue
                }
//                println()
            }

            4L -> {
                regB = bxc(regB, regC)
//                println("Pointer: $instructionPointer, opcode: $opcode, operand: $operand, regB = $regB || bxc")
            }

            5L -> {
                output.add(out(operand, regA, regB, regC))
//                println("Pointer: $instructionPointer, opcode: $opcode, operand: $operand, output add ${output.last()} || out")
            }

            6L -> {
                regB = bdv(operand, regA, regB, regC)
//                println("Pointer: $instructionPointer, opcode: $opcode, operand: $operand, regB = $regB || bdv")
            }

            7L -> {
                regC = cdv(operand, regA, regB, regC)
//                println("Pointer: $instructionPointer, opcode: $opcode, operand: $operand, regc = $regC || cdv")
            }

            else -> {
                throw Error("$opcode")
            }
        }

        instructionPointer += 2
    }

    return output

}

private fun getComboValue(operand: Long, regA: Long, regB: Long, regC: Long): Long {
    return when (operand) {
        0L, 1L, 2L, 3L -> operand
        4L -> regA
        5L -> regB
        6L -> regC
        else -> throw Error("sad")
    }
}

private fun step() {

}

private fun adv(operand: Long, regA: Long, regB: Long, regC: Long): Long {
    val denominator = powerOfTwoDenominator(operand, regA, regB, regC)
    return regA.div(denominator)
}

private fun bxl(operand: Long, regB: Long): Long {
    return operand xor regB // bitwiseXOR(operand, regB)
}

private fun bst(operand: Long, regA: Long, regB: Long, regC: Long): Long {
    return getComboValue(operand, regA, regB, regC) % 8
}

private fun jns(operand: Int, regA: Int, regB: Int, regC: Int) {
}

private fun bxc(regB: Long, regC: Long): Long {
    return regB xor regC // bitwiseXOR(regB, regC)
}

private fun out(operand: Long, regA: Long, regB: Long, regC: Long): Long {
    return getComboValue(operand, regA, regB, regC) % 8
}

private fun bdv(operand: Long, regA: Long, regB: Long, regC: Long): Long {
    val denominator = powerOfTwoDenominator(operand, regA, regB, regC)
    return regA / denominator
}

private fun cdv(operand: Long, regA: Long, regB: Long, regC: Long): Long {
    return bdv(operand, regA, regB, regC)
}

private fun powerOfTwoDenominator(operand: Long, regA: Long, regB: Long, regC: Long): Long {
    val exponent = getComboValue(operand, regA, regB, regC)
    var result = 1L
    repeat(exponent.toInt()) {
        result *= 2
    }
    return result
}

//private fun bitwiseXOR(a: Long, b: Long): Long {
//    var result = 0L
//    var bitPosition = 1
//    var tempA = a
//    var tempB = b
//
//    while (tempA > 0 || tempB > 0) {
//        val bitA = tempA % 2
//        val bitB = tempB % 2
//
//        val xorBit = if (bitA != bitB) 1 else 0
//
//        result += xorBit * bitPosition
//
//        bitPosition *= 2
//        tempA /= 2
//        tempB /= 2
//    }
//    return result
//}


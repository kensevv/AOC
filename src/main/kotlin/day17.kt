fun main() {

//    val exampleRegisterA = 729
//    val exampleRegisterB = 0
//    val exampleRegisterC = 0
//    val exampleProgram = listOf(0, 1, 5, 4, 3, 0)
//
//    val exRes = runProgram(exampleRegisterA, exampleRegisterB, exampleRegisterC, exampleProgram) // 4,6,3,5,6,3,5,2,1,0

    val inputRegisterA = 56256477
    val inputRegisterB = 0
    val inputRegisterC = 0
    val inputProgram = listOf(2, 4, 1, 1, 7, 5, 1, 5, 0, 3, 4, 3, 5, 5, 3, 0)

//    var exRes = runProgram(inputRegisterA, inputRegisterB, inputRegisterC, inputProgram)
//    var testAReg = 1_000_000_000
//    val joinToString = inputProgram.joinToString(",")
//    while (exRes != joinToString) {
//        testAReg++
//        exRes = runProgram(testAReg, inputRegisterB, inputRegisterC, inputProgram)
//        println(testAReg)
//    }

    val result = runProgram(inputRegisterA, inputRegisterB, inputRegisterC, inputProgram)

    println(result)
}

private fun runProgram(initialA: Int, initialB: Int, initialC: Int, program: List<Int>): String {
    var regA = initialA
    var regB = initialB
    var regC = initialC

    var instructionPointer = 0
    val output = mutableListOf<Int>()

    while (instructionPointer < program.size) {
        val opcode = program[instructionPointer]
        val operand = program[instructionPointer + 1]

        when (opcode) {
            0 -> regA = adv(operand, regA, regB, regC)
            1 -> regB = bxl(operand, regB)
            2 -> regB = bst(operand, regA, regB, regC)
            3 -> if (regA != 0) { // jnz
                instructionPointer = operand
                continue // Skip instruction change
            }

            4 -> regB = bxc(regB, regC)
            5 -> output.add(out(operand, regA, regB, regC))
            6 -> regB = bdv(operand, regA, regB, regC)
            7 -> regC = cdv(operand, regA, regB, regC)

            else -> throw Error("$opcode")
        }

        instructionPointer += 2
    }

    return output.joinToString(",")

}

private fun getComboValue(operand: Int, regA: Int, regB: Int, regC: Int): Int {
    return when (operand) {
        0, 1, 2, 3 -> operand
        4 -> regA
        5 -> regB
        6 -> regC
        else -> throw Error("sad")
    }
}

private fun step() {

}

private fun adv(operand: Int, regA: Int, regB: Int, regC: Int): Int {
    val denominator = powerOfTwoDenominator(operand, regA, regB, regC)
    return regA.div(denominator)
}

private fun bxl(operand: Int, regB: Int): Int {
    return bitwiseXOR(operand, regB)
}

private fun bst(operand: Int, regA: Int, regB: Int, regC: Int): Int {
    return getComboValue(operand, regA, regB, regC) % 8
}

private fun jns(operand: Int, regA: Int, regB: Int, regC: Int) {
}

private fun bxc(regB: Int, regC: Int): Int {
    return bitwiseXOR(regB, regC)
}

private fun out(operand: Int, regA: Int, regB: Int, regC: Int): Int {
    return getComboValue(operand, regA, regB, regC) % 8
}

private fun bdv(operand: Int, regA: Int, regB: Int, regC: Int): Int {
    val denominator = powerOfTwoDenominator(operand, regA, regB, regC)
    return regA / denominator
}

private fun cdv(operand: Int, regA: Int, regB: Int, regC: Int): Int {
    return bdv(operand, regA, regB, regC)
}

private fun powerOfTwoDenominator(operand: Int, regA: Int, regB: Int, regC: Int): Int {
    val exponent = getComboValue(operand, regA, regB, regC)
    var result = 1
    repeat(exponent) {
        result *= 2
    }
    return result
}

private fun bitwiseXOR(a: Int, b: Int): Int {
    var result = 0
    var bitPosition = 1
    var tempA = a
    var tempB = b

    while (tempA > 0 || tempB > 0) {
        val bitA = tempA % 2
        val bitB = tempB % 2

        val xorBit = if (bitA != bitB) 1 else 0

        result += xorBit * bitPosition

        bitPosition *= 2
        tempA /= 2
        tempB /= 2
    }
    return result
}

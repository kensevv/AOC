import java.util.*
import kotlin.math.pow

fun main() {
    val exampleInput = ("x00: 1\n" +
            "x01: 0\n" +
            "x02: 1\n" +
            "x03: 1\n" +
            "x04: 0\n" +
            "y00: 1\n" +
            "y01: 1\n" +
            "y02: 1\n" +
            "y03: 1\n" +
            "y04: 1\n" +
            "\n" +
            "ntg XOR fgs -> mjb\n" +
            "y02 OR x01 -> tnw\n" +
            "kwq OR kpj -> z05\n" +
            "x00 OR x03 -> fst\n" +
            "tgd XOR rvg -> z01\n" +
            "vdt OR tnw -> bfw\n" +
            "bfw AND frj -> z10\n" +
            "ffh OR nrd -> bqk\n" +
            "y00 AND y03 -> djm\n" +
            "y03 OR y00 -> psh\n" +
            "bqk OR frj -> z08\n" +
            "tnw OR fst -> frj\n" +
            "gnj AND tgd -> z11\n" +
            "bfw XOR mjb -> z00\n" +
            "x03 OR x00 -> vdt\n" +
            "gnj AND wpb -> z02\n" +
            "x04 AND y00 -> kjc\n" +
            "djm OR pbm -> qhw\n" +
            "nrd AND vdt -> hwm\n" +
            "kjc AND fst -> rvg\n" +
            "y04 OR y02 -> fgs\n" +
            "y01 AND x02 -> pbm\n" +
            "ntg OR kjc -> kwq\n" +
            "psh XOR fgs -> tgd\n" +
            "qhw XOR tgd -> z09\n" +
            "pbm OR djm -> kpj\n" +
            "x03 XOR y03 -> ffh\n" +
            "x00 XOR y04 -> ntg\n" +
            "bfw OR bqk -> z06\n" +
            "nrd XOR fgs -> wpb\n" +
            "frj XOR qhw -> z04\n" +
            "bqk OR frj -> z07\n" +
            "y03 OR x01 -> nrd\n" +
            "hwm AND bqk -> z03\n" +
            "tgd XOR rvg -> z12\n" +
            "tnw OR pbm -> gnj").lines()

    val actualInput = readInputLines("24")

    val (wires, gates) = parseGateAndWireInput(actualInput)

    val inputWires = wires.toMutableMap()

    // process gates
    val queue = LinkedList(gates)
    while (queue.isNotEmpty()) {
        val gate = queue.poll()
        val firstInputWireValue = inputWires[gate.firstInputWire]
        val secondInputWireValue = inputWires[gate.secondInputWire]

        if (firstInputWireValue != null && secondInputWireValue != null) {
            val gateOutputValue = gate.operator.getOutputValue(firstInputWireValue, secondInputWireValue)
            inputWires[gate.outputWire] = gateOutputValue
        } else {
            queue.add(gate)
        }
    }

    val result =
        inputWires.asSequence()
            .filter { it.key.startsWith("z") }
            .sortedByDescending { it.key }
            .joinToString("") { it.value.toString() }
            .binaryToDecimal()
    println(result)
}


data class Gate(
    val operator: GateOperator,
    val firstInputWire: String,
    val secondInputWire: String,
    val outputWire: String,
)

enum class GateOperator {
    AND, OR, XOR;

    fun getOutputValue(firstInputWire: Int?, secondInputWire: Int?): Int {
        val first = firstInputWire == 1
        val second = secondInputWire == 1
        val result = when (this) {
            AND -> first && second
            OR -> first || second
            XOR -> first != second
        }
        return if (result) 1 else 0
    }

}

fun parseGateAndWireInput(input: List<String>): Pair<Map<String, Int>, List<Gate>> {
    val wires = mutableMapOf<String, Int>()
    val gates = mutableListOf<Gate>()

    val wiresInput = input.filter { it.contains(": ") }
    val wireRegex = Regex("(\\w+): (\\d+)")

    for (wireLine in wiresInput) {
        val matchResult = wireRegex.matchEntire(wireLine)!!
        val (name, value) = matchResult.destructured
        wires[name] = value.toInt()
    }
    val gatesInput = input.filter { it.contains("->") }
    val gateRegex = Regex("(\\w+) (AND|OR|XOR) (\\w+) -> (\\w+)")

    for (gateLine in gatesInput) {

        val matchResult = gateRegex.matchEntire(gateLine)!!
        val (input1, operator, input2, output) = matchResult.destructured
        val gateOperator = GateOperator.valueOf(operator)
        gates.add(
            Gate(
                operator = gateOperator,
                firstInputWire = input1,
                secondInputWire = input2,
                outputWire = output
            )
        )
    }

    return Pair(wires, gates)
}


fun String.binaryToDecimal(): Long {
    return this.toLong(2)
}

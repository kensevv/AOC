package aoc2024.day23

import common.*

fun main() {

//    val connections = ("kh-tc\n" +
//            "qp-kh\n" +
//            "de-cg\n" +
//            "ka-co\n" +
//            "yn-aq\n" +
//            "qp-ub\n" +
//            "cg-tb\n" +
//            "vc-aq\n" +
//            "tb-ka\n" +
//            "wh-tc\n" +
//            "yn-cg\n" +
//            "kh-ub\n" +
//            "ta-co\n" +
//            "de-co\n" +
//            "tc-td\n" +
//            "tb-wq\n" +
//            "wh-td\n" +
//            "ta-ka\n" +
//            "td-qp\n" +
//            "aq-cg\n" +
//            "wq-ub\n" +
//            "ub-vc\n" +
//            "de-ta\n" +
//            "wq-aq\n" +
//            "wq-vc\n" +
//            "wh-yn\n" +
//            "ka-de\n" +
//            "kh-ta\n" +
//            "co-tc\n" +
//            "wh-qp\n" +
//            "tb-vc\n" +
//            "td-yn").lines()
    val connections = readInputLines(2024, 23)

    val graph = buildConnectionsGraph(connections)

    val allTriangles = findGraphTriangles(graph)

    val trianglesWithT = allTriangles.filter { triangle ->
        triangle.any { it.startsWith("t") }
    }
    println(trianglesWithT.size)

    val allLanConnections = findGraphLans(graph)
    val biggestLanResultString = allLanConnections.maxBy { it.size }.sorted()
    println(biggestLanResultString.joinToString(",") { it })
}

private fun findGraphTriangles(graph: Map<String, Set<String>>): Set<Set<String>> {
    val triangles = mutableSetOf<Set<String>>()

    graph.forEach { (node, neighbors) ->
        neighbors.forEach { neighbor ->
            val commonNeighbors = neighbors.intersect((graph[neighbor] ?: emptySet()).toSet())
            commonNeighbors.forEach { common ->
                triangles.add(setOf(node, neighbor, common))
            }
        }
    }
    return triangles
}

private fun findGraphLans(graph: Map<String, Set<String>>): Set<Set<String>> {
    val lans = mutableSetOf<Set<String>>()

    graph.forEach { (node, neighbors) ->
        val nodeResult = mutableSetOf(node)
        nodeResult.addAll(neighbors)
        neighbors.forEach { neighbor ->
            if (nodeResult.contains(neighbor)) {
                val neighborNodeConns = graph[neighbor]!!.plus(neighbor)
                val cantGoTo = neighbors.filter { !neighborNodeConns.contains(it) }
                nodeResult.removeAll(cantGoTo.toSet())
            }
        }
        lans.add(nodeResult)
    }
    return lans
}

private fun buildConnectionsGraph(connections: List<String>): Map<String, Set<String>> {
    val graph = mutableMapOf<String, MutableSet<String>>()
    connections.forEach { connection ->
        val (a, b) = connection.split("-")
        graph.computeIfAbsent(a) { mutableSetOf() }.add(b)
        graph.computeIfAbsent(b) { mutableSetOf() }.add(a)
    }
    return graph
}
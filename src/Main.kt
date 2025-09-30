fun isSymmetric(matrix: Array<IntArray>): Boolean {
    val size = matrix.size
    for (i in 0 until size) {
        for (j in i + 1 until size) {
            if (matrix[i][j] != matrix[j][i]) {
                return false
            }
        }
    }
    return true
}
fun main() {
    val matrix = arrayOf(
        intArrayOf(5, 9, 6, 7, 2),
        intArrayOf(9, 8, 4, 5, 3),
        intArrayOf(6, 4, 3, 8, 7),
        intArrayOf(7, 5, 8, 4, 8),
        intArrayOf(2, 3, 7, 8, 1)
    )

    println("Массив симметричен относительно главной диагонали: ${isSymmetric(matrix)}")
}
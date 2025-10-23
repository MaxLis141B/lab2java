public class Matrix2x2 {
    private double[][] matrix;

    public Matrix2x2() {
        this.matrix = new double[2][2];
    }

    public Matrix2x2(double[][] matrix) {
        this();
        if (matrix.length != 2 || matrix[0].length != 2 || matrix[1].length != 2) {
            throw new IllegalArgumentException("Matrix must be 2x2");
        }
        // this.matrix = new double[2][2];
        for (int i = 0; i < 2; i++) {
            System.arraycopy(matrix[i], 0, this.matrix[i], 0, 2);
        }
    }

    public double[][] getMatrix() {
        return this.matrix;
    }

    public double get(int i, int j) {
        return matrix[i][j];
    }

    public void setMatrix(double[][] matrix) {
        if (matrix.length != 2 || matrix[0].length != 2 || matrix[1].length != 2) {
            throw new IllegalArgumentException("Matrix must be 2x2");
        }
        for (int i = 0; i < 2; i++) {
            System.arraycopy(matrix[i], 0, this.matrix[i], 0, 2);
        }
    }

    public double getDeterminant() {
        return matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];
    }

    public Matrix2x2 getInverse() {
        double determinant = getDeterminant();
        if (determinant == 0) {
            throw new IllegalArgumentException("Matrix determinant cannot be zero");
        }

        double[][] inverse = {
                { matrix[1][1] / determinant, -matrix[0][1] / determinant },
                { -matrix[1][0] / determinant, matrix[0][0] / determinant }
        };

        return new Matrix2x2(inverse);
    }

    public Matrix2x2 multiplyMatrixOnNum(double num) {
        double[][] result = new double[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                result[i][j] = matrix[i][j] * num;
            }
        }
        return new Matrix2x2(result);
    }

    public Matrix2x2 multiplyMatrixOnMatrix(Matrix2x2 other) {
        double[][] result = new double[2][2];

        result[0][0] = this.matrix[0][0] * other.get(0,0) + this.matrix[0][1] * other.get(1,0);
        result[0][1] = this.matrix[0][0] * other.get(0,1) + this.matrix[0][1] * other.get(1,1);
        result[1][0] = this.matrix[1][0] * other.get(0,0) + this.matrix[1][1] * other.get(1,0);
        result[1][1] = this.matrix[1][0] * other.get(0,1) + this.matrix[1][1] * other.get(1,1);

        return new Matrix2x2(result);
    }
    public Matrix2x2 addMatrixOnMatrix(Matrix2x2 other) {
        double[][] result = new double[2][2];
        result[0][0] = this.matrix[0][0] + other.get(0,0);
        result[0][1] = this.matrix[0][1] + other.get(0,1);
        result[1][0] = this.matrix[1][0] + other.get(1,0);
        result[1][1] = this.matrix[1][1] + other.get(1,1);
        return new Matrix2x2(result);
    }
}

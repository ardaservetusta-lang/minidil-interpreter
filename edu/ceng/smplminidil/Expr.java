package edu.ceng.smplminidil;

interface Expr {
    
}


class Binary implements Expr {
    final Expr left;
    final Token op;
    final Expr right;

    Binary(Expr left, Token op, Expr right) {
        this.left = left;
        this.op = op;
        this.right = right;
    }
}


class Unary implements Expr {
    final Token op;
    final Expr right;

    Unary(Token op, Expr right) {
        this.op = op;
        this.right = right;
    }
}


class Literal implements Expr {
    final Object value; 

    Literal(Object value) {
        this.value = value;
    }
}


class VarExpr implements Expr {
    final String name;

    VarExpr(String name) {
        this.name = name;
    }
}


class Grouping implements Expr {
    final Expr inner;

    Grouping(Expr inner) {
        this.inner = inner;
    }
}

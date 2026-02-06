package main.ast.nodes.expr;

import main.visitor.IVisitor;
import main.ast.nodes.*;

public class FuncCall extends Expr{
    private Expr expr;
    private ArgExpr argExpr;

    public FuncCall(Expr expr){
        this.expr = expr;
        argExpr = null;
    }
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    public Expr getExpr(){ return expr; }

    public ArgExpr getArgExpr(){ return argExpr; }
    @Override
    public void setArgExpr(ArgExpr argExpr){ this.argExpr = argExpr; }
}
